package com.blackrussia.launcher.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.akexorcist.roundcornerprogressbar.RoundCornerProgressBar;
import com.blackrussia.game.R;
import com.blackrussia.launcher.other.ApiService;
import com.blackrussia.launcher.other.Utils;
import com.hzy.libp7zip.P7ZipApi;
import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.FileDownloadSampleListener;
import com.liulishuo.filedownloader.FileDownloader;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class LoaderActivity extends AppCompatActivity {
    private static final String ARCHIVE_NAME = "cache.zip";
    private static final String TEMP_DIR_NAME = "BlackRussia_cache_unpack";
    private RoundCornerProgressBar progressbar;
    private TextView textprogress;
    private TextView textloading;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_loader);
        FileDownloader.setup(this);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        progressbar = findViewById(R.id.progress_bar);
        textprogress = findViewById(R.id.loading_percent);
        textloading = findViewById(R.id.loading_text);
        startDownload();
    }

    public void startDownload() {
        File downloads = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        if (!downloads.exists()) downloads.mkdirs();
        createDownloadTask(ApiService.CACHE_DOWNLOAD_URL, downloads.getAbsolutePath()).start();
    }

    private BaseDownloadTask createDownloadTask(String url, String path) {
        return FileDownloader.getImpl().create(url)
                .setPath(new File(path, ARCHIVE_NAME).getAbsolutePath())
                .setCallbackProgressTimes(100)
                .setMinIntervalUpdateSpeed(100)
                .setListener(new FileDownloadSampleListener() {
                    @Override protected void pending(BaseDownloadTask task, int soFarBytes, int totalBytes) {
                        super.pending(task, soFarBytes, totalBytes);
                    }

                    @Override protected void progress(BaseDownloadTask task, int soFarBytes, int totalBytes) {
                        super.progress(task, soFarBytes, totalBytes);
                        long percent = totalBytes > 0 ? soFarBytes * 100L / totalBytes : 0;
                        textloading.setText("Идёт загрузка файлов игры...");
                        textprogress.setText(Utils.bytesIntoHumanReadable(soFarBytes) + " из " + Utils.bytesIntoHumanReadable(totalBytes));
                        progressbar.setProgress((int) percent);
                    }

                    @Override protected void error(BaseDownloadTask task, Throwable e) {
                        super.error(task, e);
                        Toast.makeText(getApplicationContext(), "Ошибка загрузки кеша: " + (e == null ? "неизвестная ошибка" : e.getMessage()), Toast.LENGTH_LONG).show();
                        finish();
                    }

                    @Override protected void completed(BaseDownloadTask task) {
                        super.completed(task);
                        textloading.setText("Распаковка файлов игры...");
                        textprogress.setText("Распаковка...");
                        progressbar.setProgress(100);
                        UnZipCache();
                    }
                });
    }

    public void UnZipCache() {
        final File downloads = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        final File archive = new File(downloads, ARCHIVE_NAME);
        final File temp = new File(Environment.getExternalStorageDirectory(), TEMP_DIR_NAME);
        final File gameDir = new File(Environment.getExternalStorageDirectory(), "BlackRussia");

        new Thread(() -> {
            boolean success = false;
            String error = null;
            try {
                deleteRecursively(temp);
                if (!temp.mkdirs() && !temp.isDirectory()) throw new IOException("Не удалось создать временную папку");

                P7ZipApi.executeCommand("7z x '" + archive.getAbsolutePath() + "' '-o" + temp.getAbsolutePath() + "' -aoa");
                File filesDir = findGameFilesDirectory(temp);
                if (filesDir == null) throw new IOException("В архиве не найдена папка blackrussia.online/files");

                if (!gameDir.exists() && !gameDir.mkdirs()) throw new IOException("Не удалось создать папку BlackRussia");
                copyDirectoryContents(filesDir, gameDir);

                File required = new File(gameDir, "texdb/gta3.img");
                if (!required.isFile()) throw new IOException("После распаковки не найден texdb/gta3.img. Проверь архив кеша.");
                success = true;
            } catch (Exception e) {
                error = e.getMessage();
            } finally {
                deleteRecursively(temp);
                // Keep cache.zip on failure so it can be inspected or retried.
                if (success) archive.delete();
                new File(archive.getAbsolutePath() + ".temp").delete();
            }

            final boolean installed = success;
            final String message = error;
            runOnUiThread(() -> {
                if (installed) {
                    afterDownload();
                } else {
                    Toast.makeText(LoaderActivity.this, "Не удалось установить кеш: " + message, Toast.LENGTH_LONG).show();
                    textloading.setText("Ошибка установки кеша");
                    textprogress.setText("Повторите установку");
                }
            });
        }).start();
    }

    private File findGameFilesDirectory(File root) {
        File direct = new File(root, "blackrussia.online/files");
        if (new File(direct, "texdb").isDirectory() && new File(direct, "SAMP").isDirectory()) return direct;
        File[] children = root.listFiles();
        if (children != null) {
            for (File child : children) {
                if (child.isDirectory()) {
                    File found = findGameFilesDirectory(child);
                    if (found != null) return found;
                }
            }
        }
        if (root.getName().equalsIgnoreCase("files") && new File(root, "texdb").isDirectory() && new File(root, "SAMP").isDirectory()) return root;
        return null;
    }

    private void copyDirectoryContents(File source, File destination) throws IOException {
        File[] children = source.listFiles();
        if (children == null) throw new IOException("Не удалось прочитать содержимое папки кеша");
        for (File child : children) {
            // This is the old launcher's APK bundled in the cache; it is not game data.
            if (child.isFile() && child.getName().equalsIgnoreCase("launcher.apk")) continue;
            File target = new File(destination, child.getName());
            if (child.isDirectory()) {
                if (!target.exists() && !target.mkdirs()) throw new IOException("Не удалось создать " + target.getName());
                copyDirectoryContents(child, target);
            } else {
                copyFile(child, target);
            }
        }
    }

    private void copyFile(File source, File destination) throws IOException {
        File parent = destination.getParentFile();
        if (parent != null && !parent.exists() && !parent.mkdirs()) throw new IOException("Не удалось создать папку " + parent.getName());
        try (FileInputStream in = new FileInputStream(source); FileOutputStream out = new FileOutputStream(destination)) {
            byte[] buffer = new byte[1024 * 1024];
            int count;
            while ((count = in.read(buffer)) != -1) out.write(buffer, 0, count);
            out.getFD().sync();
        }
    }

    private void deleteRecursively(File file) {
        if (file == null || !file.exists()) return;
        if (file.isDirectory()) {
            File[] children = file.listFiles();
            if (children != null) for (File child : children) deleteRecursively(child);
        }
        file.delete();
    }

    public void afterDownload() {
        Toast.makeText(this, "Игра успешно установлена!", Toast.LENGTH_SHORT).show();
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}
