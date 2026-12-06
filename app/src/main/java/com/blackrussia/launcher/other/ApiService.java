package com.blackrussia.launcher.other;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiService {
    // Прямая ссылка Dropbox на архив кеша PHOENIX RP. Файл скачивается под именем cache.zip.
    public static final String CACHE_DOWNLOAD_URL = "https://www.dropbox.com/scl/fi/8sugqu1ze1nnzzmd7z0pi/blackrussia.online.zip?rlkey=cv23fk9p3vgsuxg855wnwj3sd&st=iwue9kb1&dl=1";
    private static ApiService instance;
    private Retrofit retrofit = new Retrofit.Builder().baseUrl("https://brussia-new.reactnet.site/").addConverterFactory(GsonConverterFactory.create()).build();

   // public int port;
    //public String host;
    public String URL_GAME_FILES;
    public String URL_CLIENT;

    public Integer game;

    public Integer client;

    private ApiService() {
/*

         - Project made by Weikton (vk.com/ne.weikton)

*/
    }

    public static ApiService getInstance() {
        if (instance == null) {
            instance = new ApiService();
        }
        return instance;
    }

    public Api getApiService() {
        return this.retrofit.create(Api.class);
    }
}
