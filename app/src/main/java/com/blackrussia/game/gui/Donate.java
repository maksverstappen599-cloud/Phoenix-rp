package com.blackrussia.game.gui;

import static java.lang.String.format;
import static java.security.AccessController.getContext;

import android.app.Activity;

import com.blackrussia.game.R;
import com.blackrussia.game.gui.adapters.ActionsAdapter;
import com.blackrussia.game.gui.adapters.DonatAdapter;
import com.blackrussia.game.gui.adapters.DonateAdapter;
import com.blackrussia.game.gui.models.Actions;
import com.blackrussia.game.gui.models.Donat;
import com.blackrussia.game.gui.models.Donatee;
import com.blackrussia.launcher.adapter.NewsAdapter;
import com.blackrussia.launcher.adapter.ServersAdapter;
import com.blackrussia.launcher.model.Servers;
import com.blackrussia.launcher.other.Interface;
import com.blackrussia.launcher.other.Lists;
import com.nvidia.devtech.NvEventQueueActivity;

import android.graphics.Color;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class Donate extends AppCompatActivity {

    static RecyclerView donateRecycler, donatRecycler, actionsRecycler, ActionsRecyclerJson;
    static DonateAdapter donateAdapter;
    static DonatAdapter donatAdapter;
    static ActionsAdapter actionsAdapter;

    public  Activity activity;
    public ConstraintLayout donate_layout, donate_akijas, donate_item, donate_aks, donate_nabori, donate_center, donate_down, donate_uslugi, donate_vip;

    public LinearLayout sc_don, podt_don;
    public ImageView donate_close, plusbc, plusrub, back, imgusl;
    public Button sc_close, sc_close2, auto_button, usl_button1, usl_button2, uslugi_buy, button_okusl, button_nousl, vipsil, vipgld, vipplt;
    public TextView moneyy, bcc, keys, bp, nabori, aks, tovari, actija, vips, skins, sc1, sc2, auto, maintext,  btn1, topusl, costuscl, costpodtusl;
    public RecyclerView autoRecycler, uslugiRecycler;
    public int money, bc, autooo, uslugi_status, carid, carcost;
    public String costpodt, CarName;

    ArrayList<Actions> alist;
    public Donate(Activity aactivity) {
        activity = aactivity;
        donate_layout = activity.findViewById(R.id.donate_reytiz);
        ActionsRecyclerJson = activity.findViewById(R.id.ActionsRecyclerJson);
        donate_item = activity.findViewById(R.id.donate_item);
        donate_center = activity.findViewById(R.id.donlayot2);
        donate_akijas = activity.findViewById(R.id.donlayot1);
        donate_vip = activity.findViewById(R.id.constraintLayout4);
        donate_uslugi = activity.findViewById(R.id.uslugii);
        sc_don = activity.findViewById(R.id.donate_sc);
        podt_don = activity.findViewById(R.id.donate_podt);
        donate_close = activity.findViewById(R.id.donate_close);
        imgusl = activity.findViewById(R.id.imgusl);
        plusbc = activity.findViewById(R.id.plusbc);
        plusrub = activity.findViewById(R.id.plusrub);
        moneyy = activity.findViewById(R.id.moneydon);
        donate_down = activity.findViewById(R.id.downnn);
        bcc = activity.findViewById(R.id.bcdon);
        keys = activity.findViewById(R.id.keys);
        bp = activity.findViewById(R.id.dpass);
        nabori = activity.findViewById(R.id.dnabor);
        aks = activity.findViewById(R.id.daks);
        topusl = activity.findViewById(R.id.toptextuslugi);
        costuscl = activity.findViewById(R.id.costusl);
        tovari = activity.findViewById(R.id.tovary);
        actija = activity.findViewById(R.id.acsiy);
        auto = activity.findViewById(R.id.dtrans);
        vips = activity.findViewById(R.id.dvip);
        skins = activity.findViewById(R.id.dskins);
        costpodtusl = activity.findViewById(R.id.podt3);
        maintext = activity.findViewById(R.id.text_up);
        // autoo = activity.findViewById(R.id.textView15);
        btn1 = activity.findViewById(R.id.uslugi);
        sc_close = activity.findViewById(R.id.closesc);
        sc_close2 = activity.findViewById(R.id.butonok);
        button_okusl = activity.findViewById(R.id.butonokk);
        button_nousl = activity.findViewById(R.id.butonnoo);
        vipsil = activity.findViewById(R.id.donate_button1);
        vipgld = activity.findViewById(R.id.donate_button2);
        vipplt = activity.findViewById(R.id.donate_button3);
        auto_button = activity.findViewById(R.id.donate_buton);
        uslugi_buy = activity.findViewById(R.id.donate_butееon);
        back = activity.findViewById(R.id.dimageView22);
        sc1 = activity.findViewById(R.id.sc1);
        sc2 = activity.findViewById(R.id.sc2);
        autoRecycler = activity.findViewById(R.id.autoRecycler);
        uslugiRecycler = activity.findViewById(R.id.UslugiRecycler);
        usl_button1 = activity.findViewById(R.id.button_leftt);
        usl_button2 = activity.findViewById(R.id.button_rightt);
        donate_layout.setVisibility(View.GONE);
        sc_don.setVisibility(View.GONE);
        podt_don.setVisibility(View.GONE);
        setListeners(aactivity);

        /*Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("http://vbd.fdv.dd/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        Interface sInterface = (Interface) retrofit.create(Interface.class);
        Call<List<Actions>> acall = sInterface.getActions();

        acall.enqueue(new Callback<List<Actions>>() {
            @Override
            public void onResponse(Call<List<Actions>> call, Response<List<Actions>> response) {
                List<Actions> actions = response.body();

                for (Actions action : actions) {
                    Lists.alist.add(new Actions(action.getId(), action.getName(), action.getName2(), action.getImg(), action.getCost()));
                }
            }

            @Override
            public void onFailure(Call<List<Actions>> call, Throwable t) {
                Toast.makeText(getApplicationContext(), t.toString(), Toast.LENGTH_SHORT).show();
            }

        });*/

    }
    public void setListeners(Activity aactivity) {
        activity = aactivity;
        donate_close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                close();
            }
        });
        plusbc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                NvEventQueueActivity.getInstance().sendDonateClick(0);
            }
        });
        plusrub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                NvEventQueueActivity.getInstance().sendDonateClick(1);
            }
        });
        keys.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                NvEventQueueActivity.getInstance().sendDonateClick(2);
            }
        });
        bp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                NvEventQueueActivity.getInstance().sendDonateClick(3);
            }
        });
        skins.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                maintext.setText("СКИНЫ");
                auto.setBackgroundColor(Color.parseColor("#00990055"));
                auto.setTextColor(Color.parseColor("#ff666666"));
                vips.setBackgroundColor(Color.parseColor("#00990055"));
                vips.setTextColor(Color.parseColor("#ff666666"));
                actija.setBackgroundColor(Color.parseColor("#00990055"));
                actija.setTextColor(Color.parseColor("#ff666666"));
                skins.setTextColor(Color.parseColor("#ffffff"));
                skins.setBackgroundColor(Color.parseColor("#ffff4500"));
                nabori.setTextColor(Color.parseColor("#ff666666"));
                nabori.setBackgroundColor(Color.parseColor("#00990055"));
                aks.setTextColor(Color.parseColor("#ff666666"));
                aks.setBackgroundColor(Color.parseColor("#00990055"));
                close_auto();
                close_actions();
                show_skins();
                donate_uslugi.setVisibility(View.GONE);
                back.setVisibility(View.GONE);
                donate_vip.setVisibility(View.GONE);
                donate_akijas.setVisibility(View.GONE);
            }
        });
        nabori.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                maintext.setText("НАБОРЫ");
                auto.setBackgroundColor(Color.parseColor("#00990055"));
                auto.setTextColor(Color.parseColor("#ff666666"));
                vips.setBackgroundColor(Color.parseColor("#00990055"));
                vips.setTextColor(Color.parseColor("#ff666666"));
                actija.setBackgroundColor(Color.parseColor("#00990055"));
                actija.setTextColor(Color.parseColor("#ff666666"));
                aks.setTextColor(Color.parseColor("#ff666666"));
                aks.setBackgroundColor(Color.parseColor("#00990055"));
                nabori.setTextColor(Color.parseColor("#ffffff"));
                nabori.setBackgroundColor(Color.parseColor("#ffff4500"));
                skins.setTextColor(Color.parseColor("#ff666666"));
                skins.setBackgroundColor(Color.parseColor("#00990055"));
                close_auto();
                close_actions();
                close_skins();
                show_nabori();
                donate_uslugi.setVisibility(View.GONE);
                back.setVisibility(View.GONE);
                donate_vip.setVisibility(View.GONE);
                donate_akijas.setVisibility(View.GONE);
            }
        });
        aks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                NvEventQueueActivity.getInstance().sendDonateClick(5);
            }
        });
        actija.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                maintext.setText("АКЦИИ И СПЕЦПРЕДЛОЖЕНИЯ");
                auto.setBackgroundColor(Color.parseColor("#00990055"));
                auto.setTextColor(Color.parseColor("#ff666666"));
                vips.setBackgroundColor(Color.parseColor("#00990055"));
                vips.setTextColor(Color.parseColor("#ff666666"));
                skins.setBackgroundColor(Color.parseColor("#00990055"));
                skins.setTextColor(Color.parseColor("#ff666666"));
                actija.setTextColor(Color.parseColor("#ffffff"));
                actija.setBackgroundColor(Color.parseColor("#ffff4500"));
                aks.setBackgroundColor(Color.parseColor("#00990055"));
                aks.setTextColor(Color.parseColor("#ff666666"));
                close_auto();
                show_actions();
                donate_uslugi.setVisibility(View.GONE);
                back.setVisibility(View.GONE);
                donate_vip.setVisibility(View.GONE);
                donate_akijas.setVisibility(View.VISIBLE);
            }
        });
        vips.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                maintext.setText("VIP ПАКЕТЫ");
                auto.setBackgroundColor(Color.parseColor("#00990055"));
                auto.setTextColor(Color.parseColor("#ff666666"));
                actija.setBackgroundColor(Color.parseColor("#00990055"));
                actija.setTextColor(Color.parseColor("#ff666666"));
                vips.setTextColor(Color.parseColor("#ffffff"));
                aks.setTextColor(Color.parseColor("#ff666666"));
                aks.setBackgroundColor(Color.parseColor("#00990055"));
                nabori.setTextColor(Color.parseColor("#ff666666"));
                nabori.setBackgroundColor(Color.parseColor("#00990055"));
                vips.setBackgroundColor(Color.parseColor("#ffff4500"));
                skins.setBackgroundColor(Color.parseColor("#00990055"));
                skins.setTextColor(Color.parseColor("#ff666666"));
                close_auto();
                donate_uslugi.setVisibility(View.GONE);
                back.setVisibility(View.GONE);
                donate_akijas.setVisibility(View.GONE);
                donate_vip.setVisibility(View.VISIBLE);
            }
        });
        aks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                maintext.setText("АКСЕССУАРЫ");
                auto.setBackgroundColor(Color.parseColor("#00990055"));
                auto.setTextColor(Color.parseColor("#ff666666"));
                actija.setBackgroundColor(Color.parseColor("#00990055"));
                actija.setTextColor(Color.parseColor("#ff666666"));
                aks.setTextColor(Color.parseColor("#ffffff"));
                aks.setBackgroundColor(Color.parseColor("#ffff4500"));
                skins.setBackgroundColor(Color.parseColor("#00990055"));
                skins.setTextColor(Color.parseColor("#ff666666"));
                vips.setTextColor(Color.parseColor("#ff666666"));
                vips.setBackgroundColor(Color.parseColor("#00990055"));
                nabori.setTextColor(Color.parseColor("#ff666666"));
                nabori.setBackgroundColor(Color.parseColor("#00990055"));
                close_auto();
                close_actions();
                show_aks();
                donate_uslugi.setVisibility(View.GONE);
                back.setVisibility(View.GONE);
                donate_vip.setVisibility(View.GONE);
                donate_akijas.setVisibility(View.GONE);
            }
        });
        vipsil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                NvEventQueueActivity.getInstance().sendDonateClick(14);
            }
        });
        vipgld.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                NvEventQueueActivity.getInstance().sendDonateClick(15);
            }
        });
        vipplt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                NvEventQueueActivity.getInstance().sendDonateClick(16);
            }
        });
        sc_close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                close_sc();
            }
        });
        sc_close2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                close_sc();
            }
        });
        auto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                donate_akijas.setVisibility(View.GONE);
                maintext.setText("ТРАНСПОРТ");
                actija.setBackgroundColor(Color.parseColor("#00990055"));
                actija.setTextColor(Color.parseColor("#ff666666"));
                vips.setBackgroundColor(Color.parseColor("#00990055"));
                vips.setTextColor(Color.parseColor("#ff666666"));
                skins.setBackgroundColor(Color.parseColor("#00990055"));
                skins.setTextColor(Color.parseColor("#ff666666"));
                auto.setTextColor(Color.parseColor("#ffffff"));
                auto.setBackgroundColor(Color.parseColor("#ffff4500"));
                nabori.setTextColor(Color.parseColor("#ff666666"));
                nabori.setBackgroundColor(Color.parseColor("#00990055"));
                aks.setTextColor(Color.parseColor("#ff666666"));
                aks.setBackgroundColor(Color.parseColor("#00990055"));
                back.setVisibility(View.GONE);
                donate_uslugi.setVisibility(View.GONE);
                donate_vip.setVisibility(View.GONE);
                show_auto();
                if(autooo == 1) {
                    back.setVisibility(View.VISIBLE);
                }
            }
        });

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                tovari.setBackgroundColor(Color.parseColor("#00990055"));
                tovari.setTextColor(Color.parseColor("#ff666666"));
                btn1.setTextColor(Color.parseColor("#ffffff"));
                btn1.setBackgroundColor(Color.parseColor("#ffff4500"));
                donate_center.setVisibility(View.GONE);
                donate_down.setVisibility(View.GONE);
                maintext.setVisibility(View.GONE);
                back.setVisibility(View.GONE);
                donate_uslugi.setVisibility(View.VISIBLE);
                show_uslugi();
                autooo = 0;
            }
        });
        uslugi_buy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                podt_don.setVisibility(View.VISIBLE);
                costpodtusl.setText(costpodt + " BC?");
            }
        });
        button_nousl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                podt_don.setVisibility(View.GONE);
            }
        });
        button_okusl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                podt_don.setVisibility(View.GONE);
                if(autooo == 1) {
                    NvEventQueueActivity.getInstance().buycar(carid, carcost,  1);
                }
                else {
                    if(uslugi_status != 0) NvEventQueueActivity.getInstance().sendDonateClick(uslugi_status + 5);
                    else NvEventQueueActivity.getInstance().sendDonateClick(6);
                }

            }
        });
        tovari.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                btn1.setBackgroundColor(Color.parseColor("#00990055"));
                btn1.setTextColor(Color.parseColor("#ff666666"));
                tovari.setTextColor(Color.parseColor("#ffffff"));
                tovari.setBackgroundColor(Color.parseColor("#ffff4500"));
                donate_uslugi.setVisibility(View.GONE);
                donate_center.setVisibility(View.VISIBLE);
                donate_down.setVisibility(View.VISIBLE);
                maintext.setVisibility(View.VISIBLE);
                if(autooo == 1) {
                    back.setVisibility(View.VISIBLE);
                }
            }
        });
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                back.setVisibility(View.GONE);
                close_auto();
                show_auto();
            }
        });
    }
    public void show(int money, int bc) {

        donate_layout.setVisibility(View.VISIBLE);
        this.money = money;
        this.bc = bc;
        DecimalFormat formatter = new DecimalFormat();
        DecimalFormatSymbols symbols = DecimalFormatSymbols.getInstance();
        symbols.setGroupingSeparator(' ');
        formatter.setDecimalFormatSymbols(symbols);
        String mon = formatter.format(money);
        String bcs = formatter.format(bc);
        moneyy.setText(mon);
        bcc.setText(bcs);
        show_actions();
        //moneyy.setText(new Formatter().format("%d%s", Integer.valueOf(money), "").toString());
        //bcc.setText(new Formatter().format("%d%s", Integer.valueOf(bc), "").toString());
        NvEventQueueActivity.getInstance().togglePlayer(1);
    }

    public void close() {
        donate_layout.setVisibility(View.GONE);
        NvEventQueueActivity.getInstance().togglePlayer(0);
    }

    public void update(int money, int bc) {
        this.money = money;
        this.bc = bc;
        DecimalFormat formatter = new DecimalFormat();
        DecimalFormatSymbols symbols = DecimalFormatSymbols.getInstance();
        symbols.setGroupingSeparator(' ');
        formatter.setDecimalFormatSymbols(symbols);
        String mon = formatter.format(money);
        String bcs = formatter.format(bc);
        moneyy.setText(mon);
        bcc.setText(bcs);
        //moneyy.setText(new Formatter().format("%d%s", Integer.valueOf(money), "").toString());
        //bcc.setText(new Formatter().format("%d%s", Integer.valueOf(bc), "").toString());
    }
    public void show_sc(int money, int bc) {
        this.money = money;
        this.bc = bc;
        sc_don.setVisibility(View.VISIBLE);
        if(money == -1) {
            sc1.setText("ВЫ УСПЕШНО ПРИОБРЕЛИ ДАННЫЙ ТОВАР");
            sc2.setText("СПАСИБО ЗА ОПЕРАЦИЮ!");
        }
        else if(money == -777) {
            sc1.setText(format("ВЫ УСПЕШНО ПРИОБРЕЛИ %s", getNameAuto()));
            sc2.setText("ДЛЯ ТОГО ЧТОБЫ ЗАГРУЗИТЬ АВТО,\nИСПОЛЬЗУЙТЕ /CAR");
        }
        else if(money == -666) {
            sc1.setText("ВЫ УСПЕШНО ПРИОБРЕЛИ НОВУЮ ОДЕЖДУ\nОНА НАДЕТА НА ВАС");
            sc2.setText("ТЕПЕРЬ ВЫ ВЫГЛЯДИТЕ КАК\nНАСТОЯЩИЙ МОДНИК!");
        }
        else {
            sc1.setText(new Formatter().format("ВЫ ПЕРЕВЕЛИ %d BC В %d РУБЛЕЙ", Integer.valueOf(money), Integer.valueOf(bc)).toString());
            sc2.setText("СПАСИБО ЗА ОПЕРАЦИЮ!");
        }

    }
    public void close_sc() {
        sc_don.setVisibility(View.GONE);
    }


    private void setDonateRecycler(List<Donatee> donateList) {
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager (this, RecyclerView.HORIZONTAL, false);

        donateRecycler = activity.findViewById(R.id.autoRecycler);
        donateRecycler.setLayoutManager(layoutManager);

        donateAdapter = new DonateAdapter(activity, donateList);
        donateRecycler.setAdapter(donateAdapter);
    }
    private void setActionRecycler(List<Actions> actionsList) {
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager (this, RecyclerView.HORIZONTAL, false);

        actionsRecycler = activity.findViewById(R.id.ActionsRecycler);
        actionsRecycler.setLayoutManager(layoutManager);

        actionsAdapter = new ActionsAdapter(activity, actionsList);
        actionsRecycler.setAdapter(actionsAdapter);


    }

    private void setDonatRecycler(List<Donat> donatList) {
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager (this, RecyclerView.VERTICAL, false);

        donatRecycler = activity.findViewById(R.id.UslugiRecycler);
        donatRecycler.setLayoutManager(layoutManager);

        donatAdapter = new DonatAdapter(activity, donatList);
        donatRecycler.setAdapter(donatAdapter);
    }
    public void show_uslugi() {

        List<Donat> donatList = new ArrayList<>();
        donatList.add(new Donat(1, "ИЗМЕНИТЬ ИМЯ", "50", "change_nickname"));
        donatList.add(new Donat(2, "СНЯТЬ ВАРН", "100", "delete_warn"));
        donatList.add(new Donat(3, "ВСЕ ЛИЦЕНЗИИ", "150", "licenses"));
        donatList.add(new Donat(4, "ПОКУПКА СИЛЫ", "300", "power"));
        donatList.add(new Donat(5, "САБВУФЕР PIONEER", "1000", "subwoofer"));
        donatList.add(new Donat(6, "ДОП. СЛОТ НА АВТО", "100", "add_car_slot"));
        donatList.add(new Donat(7, "НОМЕРА НА АВТО", "85", "buy_car_number"));
        donatList.add(new Donat(8, "НОМЕР ТЕЛЕФОНА", "70", "phone_number"));
        setDonatRecycler(donatList);
        uslugiRecycler.setVisibility(View.VISIBLE);
        topusl.setText("ИЗМЕНИТЬ ИМЯ");
        costuscl.setText("50 BC");
        imgusl.setImageResource(R.drawable.change_nickname);
        costpodt = "50";
        uslugi_status = 1;
    }

    public void upd_usl(String name, String cost, String img, int id) {

        this.uslugi_status = id;
        this.costpodt = cost;
        topusl.setText(name);
        costuscl.setText(cost + " BC");
        int imgid = activity.getResources().getIdentifier(img, "drawable", activity.getPackageName());
        imgusl.setImageResource(imgid);
    }
    public void show_auto() {

        List<Donatee> donateList = new ArrayList<>();
        donateList.add(new Donatee(1, "ЭКОНОМ", "", "", "auto_econom", 0));
        donateList.add(new Donatee(2, "СРЕДНИЙ", "","", "auto_middle",0 ));
        donateList.add(new Donatee(3, "ПРЕМИУМ", "","", "auto_premium",0 ));
        donateList.add(new Donatee(4, "МОТО", "","","auto_moto", 0));
        donateList.add(new Donatee(5, "УНИКАЛЬНЫЕ","", "","auto_unique",0 ));
        donateList.add(new Donatee(6, "ГРУЗОВОЙ","", "","auto_gruz", 0));
        donateList.add(new Donatee(7, "ЯХТЫ", "","","auto_yacht", 0));
        setDonateRecycler(donateList);
        autoRecycler.setVisibility(View.VISIBLE);
    }
    public void close_auto() {

        autoRecycler.setVisibility(View.GONE);
        autooo = 0;
    }
    public void close_actions() {

        //actionsRecycler.setVisibility(View.GONE);
        autooo = 0;
    }
    public void close_skins() {

        //actionsRecycler.setVisibility(View.GONE);
        autooo = 0;
    }
    public  void show_nizk() {

        close_auto();
        List<Donatee> donateList = new ArrayList<>();
        donateList.add(new Donatee(8, "ЗАЗ", "968М","auto_zaz", "",10));
        donateList.add(new Donatee(9, "ВАЗ", "1111", "auto_1111","", 15));
        donateList.add(new Donatee(10, "ВАЗ", "2101", "auto_2101", "",30));
        donateList.add(new Donatee(11, "ГАЗ", "Волга 2410", "auto_volga","", 40));
        donateList.add(new Donatee(12, "ВАЗ", "2106", "auto_2106", "",42));
        donateList.add(new Donatee(13, "VOLKSWAGEN", "Golf GTI 2", "auto_golfnizk","", 70));
        donateList.add(new Donatee(14, "ВАЗ", "2107", "auto_2107","", 75));
        donateList.add(new Donatee(15, "ВАЗ", "2108", "auto_2108", "",85));
        donateList.add(new Donatee(16, "ВАЗ", "2109", "auto_2108","", 90));
        donateList.add(new Donatee(17, "ВАЗ", "2110", "auto_2110","", 95));
        donateList.add(new Donatee(18, "ВАЗ", "2114", "auto_2114","",97));
        donateList.add(new Donatee(19, "ВАЗ", "2115", "auto_2115","", 105));
        donateList.add(new Donatee(20, "VOLVO", "242 DL", "auto_volvo242dl", "",125));
        donateList.add(new Donatee(21, "ВАЗ", "2170", "auto_priora", "",150));
        donateList.add(new Donatee(22, "BMW", "M3 E30", "auto_bmwe30","", 150));
        donateList.add(new Donatee(23, "НИВА", "Urban", "auto_niva", "",175));
        donateList.add(new Donatee(24, "MAZDA", "Sedan 3", "auto_mazda", "",190));
        donateList.add(new Donatee(25, "TOYOTA", "Mark II", "auto_mark2", "",210));
        donateList.add(new Donatee(26, "MERSEDES-BENZ", "W124", "auto_mersw124", "",220));
        donateList.add(new Donatee(27, "MERSEDES-BENZ", "E420 W210", "auto_mersw210", "",350));
        setDonateRecycler(donateList);
        autoRecycler.setVisibility(View.VISIBLE);
        back.setVisibility(View.VISIBLE);
        autooo = 1;
    }

    public  void show_sredn() {
        close_auto();
        List<Donatee> donateList = new ArrayList<>();
        donateList.add(new Donatee(28, "NISSAN", "Skyline R34","auto_skyline", "",340));
        donateList.add(new Donatee(29, "AUDI", "A4", "auto_audia4", "",375));
        donateList.add(new Donatee(30, "BMW", "M5 E39", "auto_bmwe39","", 400));
        donateList.add(new Donatee(31, "HYUNDAI", "Solaris", "auto_hyndai", "",415));
        donateList.add(new Donatee(32, "VOLKSWAGEN", "Polo", "auto_polo", "",425));
        donateList.add(new Donatee(33, "MERSEDES-BENZ", "S600 W140", "auto_mersw140", "",450));
        donateList.add(new Donatee(35, "BMW", "M3 E46", "auto_bmwe46", "",525));
        donateList.add(new Donatee(36, "ACURA", "TSX", "auto_acura", "",575));
        donateList.add(new Donatee(37, "VOLKSWAGEN", "GOLF GTI", "auto_goldsredn","",700));
        donateList.add(new Donatee(34, "FORD", "Focus RS", "auto_focus", "",900));
        donateList.add(new Donatee(38, "MITSUBISHI", "Lancer EVO X", "auto_lanser", "",1000));
        donateList.add(new Donatee(39, "SUBARU", "WRX STI", "auto_subaru", "",1100));
        donateList.add(new Donatee(40, "TOYOTA", "Camry 2019", "auto_camry","", 1200));
        donateList.add(new Donatee(41, "FORD", "Mustang GT", "auto_mustang", "",1300));
        donateList.add(new Donatee(42, "MERSEDES-BENZ", "A45 AMG", "auto_mersa45", "",1400));
        donateList.add(new Donatee(43, "ALFA ROMEO", "Gullia", "auto_alfa","", 1500));
        donateList.add(new Donatee(44, "INFINITI", "Q60S", "auto_infiniti", "",1600));
        donateList.add(new Donatee(45, "VOLVO", "V60 T6", "auto_v60", "",1750));
        setDonateRecycler(donateList);
        autoRecycler.setVisibility(View.VISIBLE);
        back.setVisibility(View.VISIBLE);
        autooo = 1;
    }

    public  void show_visok() {
        close_auto();
        List<Donatee> donateList = new ArrayList<>();
        donateList.add(new Donatee(46, "VOLVO", "XC90", "auto_xc90", "",2100));
        donateList.add(new Donatee(47, "CHEVROLET", "Camaro ZL1", "auto_camaro", "",2300));
        donateList.add(new Donatee(48, "BMW", "Z4 M4Oi", "auto_bmwz4","", 2450 ));
        donateList.add(new Donatee(49, "BMW", "M4 F84", "auto_bmwm4", "",2750));
        donateList.add(new Donatee(50, "FORD", "Raptor F-150", "auto_raptor", "",2880));
        donateList.add(new Donatee(51, "AUDI", "Q8", "auto_audiq7", "",3000));
        donateList.add(new Donatee(52, "DODGE DEMON", "SRT", "auto_dodge", "",3050));
        donateList.add(new Donatee(53, "MERSEDES-BENZ", "GT63s", "auto_mersgt63s","", 3500));
        donateList.add(new Donatee(54, "CADILAC", "Escalade", "auto_kadilac","", 3600));
        donateList.add(new Donatee(55, "NISSAN", "GT-R R35", "auto_nisangtr", "",3950));
        donateList.add(new Donatee(56, "BMW", "X6M F16", "auto_bmwx6m", "",4100));
        donateList.add(new Donatee(57, "PORSCHE", "Panamera S", "auto_porshpanamera", "",4200));
        donateList.add(new Donatee(58, "PORSCHE", "911 Carrera", "auto_porsh911", "",4500));;
        donateList.add(new Donatee(59, "BMW", "M5 F90", "auto_bmwf90", "",4750));
        donateList.add(new Donatee(60, "AUDI", "RS6 C7", "auto_audirc6", "",5000));
        donateList.add(new Donatee(61, "RANGE ROVER", "SVR", "auto_range", "",5000));
        donateList.add(new Donatee(62, "MERSEDES-BENZ", "CLS63 AMG", "auto_merscls63", "",5150));
        donateList.add(new Donatee(63, "AUDI", "R8 V10", "auto_audir8", "",5500));
        donateList.add(new Donatee(64, "BMW", "i8 drive", "auto_bmwi8", "",6300));
        donateList.add(new Donatee(65, "MERSEDES-BENZ", "GT-R", "auto_mersgtr", "",6750));
        donateList.add(new Donatee(66, "MCLAREN", "600 LT", "auto_maclaren", "",7000));
        donateList.add(new Donatee(67, "MERSEDES-BENZ", "G65 AMG", "auto_gelik", "", 8525));
        donateList.add(new Donatee(68, "FERRARI", "488 GTB", "auto_fera", "",8750));
        donateList.add(new Donatee(69, "ASTON MARTIN", "DB11", "auto_aston", "",9250));
        donateList.add(new Donatee(70, "LAMBORGINI ", "Aventador S", "auto_lamba", "",10000));
        setDonateRecycler(donateList);
        autoRecycler.setVisibility(View.VISIBLE);
        back.setVisibility(View.VISIBLE);
        autooo = 1;
    }

    public  void show_moto() {
        close_auto();
        List<Donatee> donateList = new ArrayList<>();
        donateList.add(new Donatee(71, "RACER SPORT", "Скутер", "auto_racer", "",10));
        donateList.add(new Donatee(72, "APRILLA", "MXV 450", "auto_aprilla", "",45));
        donateList.add(new Donatee(73, "DUCATI", "SuperSport S", "auto_ducatisupersport","", 915));
        donateList.add(new Donatee(74, "DUCATI", "XDiavel S", "auto_ducatixdiavels", "",1000));
        donateList.add(new Donatee(75, "YAMAHA", "FZ-10", "auto_yamahafz10", "",2250));
        donateList.add(new Donatee(76, "BMW", "S 1000 RR", "auto_bmws1000rr", "",3500));
        donateList.add(new Donatee(77, "SUZUKI", "GSX-R750", "auto_suzukigsxr750", "",4000));
        donateList.add(new Donatee(78, "KAWASAKI", "Ninja H2R", "auto_kawasakininja", "",5000));
        setDonateRecycler(donateList);
        autoRecycler.setVisibility(View.VISIBLE);
        back.setVisibility(View.VISIBLE);
        autooo = 1;
    }
    public  void show_skins() {
        close_auto();
        List<Donatee> donateList = new ArrayList<>();
        donateList.add(new Donatee(88, "РИКАРДО МИЛОС", "флексер", "skin_milos", "",2500));
        donateList.add(new Donatee(89, "НЕКОГЛАЙ", "твой краш", "skin_nekoglai", "",5000));
        donateList.add(new Donatee(90, "ИВАН ЗОЛО", "бабочки", "skin_ivanzolo", "",5000));
        donateList.add(new Donatee(91, "СНЕГУРОЧКА", "в юбке", "skin_snegurochka1", "",1500));
        donateList.add(new Donatee(92, "ШЛЯПНИК", "из Алисы", "skin_shlyapnik", "",2500));
        donateList.add(new Donatee(93, "САНТА КЛАУС", "иностранец", "skin_santa", "",2500));
        donateList.add(new Donatee(94, "ДЕД МОРОЗ", "отечественный", "skin_dedmoroz", "",2500));
        donateList.add(new Donatee(95, "ДЕВОЧКА-КРОЛИК", "обычная", "skin_girlrabbit", "",2500));
        donateList.add(new Donatee(96, "СНЕГУРОЧКА", "внучка Деда", "skin_sneg1", "",2500));
        donateList.add(new Donatee(97, "СНЕГУРОЧКА", "молодежная", "skin_sneg2", "",3000));
        donateList.add(new Donatee(98, "КЕВИН", "один дома", "skin_kevin", "",5000));
        donateList.add(new Donatee(99, "ДЕД МОРОЗ", "голубой", "skin_ded", "", 5000));
        donateList.add(new Donatee(100, "ДЕВОЧКА-КРОЛИК", "новогодняя", "skin_krolik", "",5000));
        donateList.add(new Donatee(101, "ДЕВУШКА", "на коньках", "skin_devochka12", "",5000));
        donateList.add(new Donatee(102, "МУЖЧИНА", "на коньках", "skin_muzhick1", "",5000));
        donateList.add(new Donatee(103, "МАЛФОЙ", "блогер", "skin_malfoy", "",500));
        donateList.add(new Donatee(104, "LMIKE", "блогер", "skin_lmike", "",1000));
        donateList.add(new Donatee(105, "МЕКСУ ВЕЩАЕТ", "блогер", "skin_mekcy", "",1000));
        donateList.add(new Donatee(106, "БАТОРИ", "блогер", "skin_bathory", "",1500));
        donateList.add(new Donatee(107, "ЭЛЛЕР", "блогер", "skin_eller", "",2280));
        donateList.add(new Donatee(108, "ИЛОН МАСК", "гений", "skin_ilon", "",2500));
        donateList.add(new Donatee(109, "МИХАИЛ ЛИТВИН", "блогер", "skin_litvin", "", 2500));
        donateList.add(new Donatee(110, "ДАНЯ МИЛОХИН", "тиктокер", "skin_milokhin", "",2500));
        donateList.add(new Donatee(111, "ДАВИДЫЧ", "блогер", "skin_davidich", "", 2500));
        donateList.add(new Donatee(112, "МОРГЕНШТЕРН", "аристократ", "skin_morgenshern", "",2500));
        donateList.add(new Donatee(113, "МЕССИ", "футболист", "skin_messi", "",2500));
        donateList.add(new Donatee(114, "РОНАЛДУ", "футболист", "skin_ronaldo", "",2500));
        donateList.add(new Donatee(115, "ВЕДЬМА", "пугает по ночам", "skin_vedma", "",2000));
        donateList.add(new Donatee(116, "ШЕГГИ", "друг Скуби-Ду", "skin_sheggi", "",300));
        donateList.add(new Donatee(117, "ВЕЛМА", "героиня Скуби-Ду", "skin_velma", "",300));
        donateList.add(new Donatee(118, "ХАРЛИ", "милашка из ДиСи", "skin_harli", "",300));
        donateList.add(new Donatee(119, "ПИВОЗАВР", "лучшая футболка лета", "skin_pivo1", "",300));
        donateList.add(new Donatee(120, "ДАФФНА", "красавица из Скуби-Ду", "skin_daffna", "",300));
        donateList.add(new Donatee(121, "ФРЕД ДЖОНС", "красавчик из Скуби-Ду", "skin_fred", "",30000));
        donateList.add(new Donatee(122, "ИГЛА", "преступник", "skin_igla", "",3000));
        donateList.add(new Donatee(123, "БАРЫГА", "преступник", "bariga", "",3000));
        donateList.add(new Donatee(122, "ЗАКЛЮЧЕННЫЙ", "преступник", "skin_zakl", "",3000));
        donateList.add(new Donatee(123, "ЗАКЛЮЧЕННАЯ", "преступник", "skin_zakl1", "",3000));
        donateList.add(new Donatee(124, "СОВЕТСКИЙ СОЛДАТ", "мужчинв", "skin_soldier", "",2500));
        donateList.add(new Donatee(125, "СОВЕТСКАЯ СОЛДАТКА", "женщина", "skin_soldier1", "",2500));
        donateList.add(new Donatee(126, "ВЕДЬМА", "милашка Ди", "skin_milashka", "",350));
        donateList.add(new Donatee(127, "СЕВЕРУС СНЕГГ", "профессор-маг", "skin_severus", "",2500));
        donateList.add(new Donatee(129, "КРИК", "очень страшный", "skin_krik", "",5000));
        donateList.add(new Donatee(130, "ДЖАРАХОВ", "рэпер", "skin_dzharahov", "",2500));
        donateList.add(new Donatee(131, "КУПЛИНОВ", "геймер", "skin_kuplinov", "",3000));
        donateList.add(new Donatee(132, "БРАЙН МАПС", "блогер", "skin_maps", "",3000));
        donateList.add(new Donatee(134, "ФРЕДДИ КРЮГЕР", "лучший друг твоих подруг", "skin_kruger", "",3000));
        donateList.add(new Donatee(135, "ХАРЛИ КВИНН", "суперзлодейка", "skin_harlie12", "",3000));
        donateList.add(new Donatee(136, "ПЕННИВАЙЗ", "добрый клоун", "skin_penniwayz", "",3000));
        donateList.add(new Donatee(137, "ДЖЕЙСОН", "почти как Стетхем", "skin_jason", "",3000));
        donateList.add(new Donatee(138, "ПАЛПАТИН", "лорд ситхов", "skin_palpatin", "",3000));
        donateList.add(new Donatee(139, "БУСТЕР", "стример", "skin_buster", "",3000));
        donateList.add(new Donatee(140, "КИМ ЧЕН ЫН", "глава КНДР", "skin_kim", "",3000));
        donateList.add(new Donatee(141, "В. В. ПУТИН", "президент РФ", "skin_putin", "",3000));
        donateList.add(new Donatee(142, "ВЛАД А4", "блогер", "skin_a4", "",3000));
        donateList.add(new Donatee(143, "ЛЕДИ ДИМИТРЕСКУ", "настоящая госпожа", "skin_ledie", "",2500));
        donateList.add(new Donatee(145, "МУХАНОВ КИРИЛЛ", "мужчина", "skin_kirill", "",15000));
        donateList.add(new Donatee(146, "ФИРМЕННАЯ ОДЕЖДА", "BLACK RUSSIA", "skin_adm", "",30000));
        setDonateRecycler(donateList);
        autoRecycler.setVisibility(View.VISIBLE);
        back.setVisibility(View.VISIBLE);
        autooo = 1;
    }
    public  void show_nabori() {
        close_auto();
        List<Donatee> donateList = new ArrayList<>();
        donateList.add(new Donatee(155, "СЕЛЬЧАНИН", "", "packet_selchanin", "",110));
        donateList.add(new Donatee(156, "БАНДИТ", "", "packet_bandit", "",350));
        donateList.add(new Donatee(157, "МОЛОДОЙ", "", "packet_yung", "",360));
        donateList.add(new Donatee(158, "ГАНГСТЕР", "", "packet_gangster", "",540));
        donateList.add(new Donatee(1588, "КРАСАВЧИК", "", "hw_fred", "",650));
        donateList.add(new Donatee(1581, "КРАСОТКА", "", "hw_daffna", "",900));
        donateList.add(new Donatee(159, "ГОНЩИК ", "", "packet_ghost_racer", "", 915));
        donateList.add(new Donatee(160, "ДЕПУТАТ", "", "packet_deputat", "", 1250));
        donateList.add(new Donatee(1583, "ВЕДЬМА", "", "hw_scream", "",2000));
        donateList.add(new Donatee(1582, "УЛЫБКА ЗЛА", "", "hw_smile", "",2100));
        donateList.add(new Donatee(1589, "СТРАШИЛА", "", "hw_kruger", "",3900));
        donateList.add(new Donatee(1584, "СМЕРТЬ С КОСОЙ", "", "hw_scream", "",3900));
        donateList.add(new Donatee(161, "МАФИОЗИ", "", "packet_mafiozi", "",4000));
        donateList.add(new Donatee(162, "МАЖОР", "", "packet_mazhor", "",5800));
        setDonateRecycler(donateList);
        autoRecycler.setVisibility(View.VISIBLE);
        back.setVisibility(View.VISIBLE);
        autooo = 1;
    }

    public  void show_aks() {
        close_auto();
        List<Donatee> donateList = new ArrayList<>();
        donateList.add(new Donatee(163, "МАСКА ОЛЕНЯ", "", "aks_olen", "",300));
        donateList.add(new Donatee(164, "БЫЛЫЕ РОГА", "", "aks_roga", "",300));
        donateList.add(new Donatee(165, "УШИ ЭЛЬФА", "", "aks_elfa", "",300));
        donateList.add(new Donatee(166, "МАСКА ЕЛОЧКИ"  , "", "aks_elka", "",300));
        donateList.add(new Donatee(167, "РОЖДЕСТВЕНСКИЕ РОГА", "", "aks_rogar", "",300));
        donateList.add(new Donatee(168, "МАСКА ДЕДА МОРОЗА ", "", "aks_ded", "",300));
        donateList.add(new Donatee(169, "ШАПКА-УШАНКА", "", "aks_ushanka", "",300));
        donateList.add(new Donatee(170, "НОВОГОДНИЙ КЕЙС", "", "aks_keys", "",300));
        donateList.add(new Donatee(171, "НОВОГОДНИЙ МИШКА", "", "aks_mishka", "",300));
        donateList.add(new Donatee(172, "МАСКА СНЕГУРОЧКА", "", "aks_snegurochka", "",300));
        donateList.add(new Donatee(173, "МАСКА СНЕГОВИКА", "", "aks_snegovik", "",300));
        donateList.add(new Donatee(174, "СУМКА СНЕГОВИКА", "", "aks_sumka", "",300));
        donateList.add(new Donatee(175, "КОРОНА ДЕМОНА", "", "aks_koronademon", "",700));
        donateList.add(new Donatee(176, "КРЫЛЬЯ АНГЕЛА", "", "aks_krilyaangela", "",600));
        donateList.add(new Donatee(177, "КЕЙС МАКИТА", "", "aks_keysmakit", "",600));
        donateList.add(new Donatee(178, "КЕЙС ЧЕРНЫЙ", "", "aks_keysblackk", "",500));
        donateList.add(new Donatee(179, "КЕЙС СЕРЫЙ", "", "aks_seriyy", "",500));
        donateList.add(new Donatee(180, "ЗОЛОТАЯ КОРОНА", "", "aks_goldkorona", "",300));
        donateList.add(new Donatee(181, "КОРОНА КОРОЛЯ", "", "aks_koronakorolya", "",300));
        donateList.add(new Donatee(182, "СЕРЕБРЯНАЯ КОРОНА", "", "aks_serebryannay", "",300));
        donateList.add(new Donatee(183, "ЛАВРОВЫЙ ВЕНЕЦ", "", "aks_lavrovivenec", "",300));
        donateList.add(new Donatee(184, "ДИАДЕМА", "", "aks_diadema", "",300));
        donateList.add(new Donatee(185, "ОЧКИ ДОЛЛАР", "", "aks_dollars", "",300));
        donateList.add(new Donatee(186, "ОЧКИ ДЕНЬ РОЖДЕНИЯ", "", "aks_ochkidr", "",300));
        donateList.add(new Donatee(187, "ПРАЗДНИЧНЫЙ КОЛПАК", "", "aks_kolpack", "",300));
        donateList.add(new Donatee(188, "НЕОНОВЫЕ ОЧКИ", "", "aks_ochkineon1", "",300));
        donateList.add(new Donatee(189, "НЕОНОВЫЕ ОЧКИ", "", "aks_ochkineon2", "",300));
        donateList.add(new Donatee(190, "НЕОНОВЫЕ ОЧКИ", "", "aks_ochkineon3", "",300));
        donateList.add(new Donatee(193, "ОЧКИ ПИКСЕЛИ", "", "aks_pixelochki", "",300));
        donateList.add(new Donatee(194, "ШАР", "", "aks_shar1", "",300));
        donateList.add(new Donatee(195, "ШАР", "", "aks_shar2", "",300));
        donateList.add(new Donatee(196, "ШАР", "", "aks_shar3", "",300));
        donateList.add(new Donatee(197, "ДЕРЕВЯННЫЙ", "", "aks_derevyanni", "",300));
        donateList.add(new Donatee(198, "БЕРЕТ GUCCI", "", "aks_gucciberet", "",900));
        donateList.add(new Donatee(200, "БЕЛАЯ ПАНАМА", "", "aks_whitepanama", "",400));
        donateList.add(new Donatee(201, "ЧЕРНАЯ ПАНАМА", "", "aks_blackpanama", "",400));
        donateList.add(new Donatee(202, "СЕРАЯ ПАНАМА", "", "aks_seriyaapanama", "",400));
        donateList.add(new Donatee(203, "ТЕМНАЯ ПАНАМА", "", "aks_temniypanama", "",400));
        donateList.add(new Donatee(204, "БЕЛАЯ ПАНАМА", "", "aks_whiteeepanama", "",300));
        donateList.add(new Donatee(205, "ЧЕРНАЯ ПАНАМА", "", "aks_chernayyaapanama", "",300));
        donateList.add(new Donatee(206, "ВЫСОКАЯ ПАНАМА", "", "aks_visokaya", "",300));
        donateList.add(new Donatee(207, "ЧЕРНАЯ ШАПКА", "", "aks_blackshapkl", "",300));
        donateList.add(new Donatee(208, "ПОСОХ-ЗОНТ", "", "aks_posohzont", "",300));
        donateList.add(new Donatee(209, "КАНДИБОБЕР", "", "aks_kandiebober", "",300));
        donateList.add(new Donatee(210, "СИНИЙ ПОСОХ", "", "aks_siniyaposoxa", "",300));
        donateList.add(new Donatee(211, "ЛЕДЯНОЙ ПОСОХ", "", "aks_ledyanoyposox", "",300));
        donateList.add(new Donatee(212, "ГОЛУБОЙ ПОСОХ", "", "aks_goluboyposox", "",300));
        donateList.add(new Donatee(213, "НОВОГОДНИЙ ТОПОРИК", "", "aks_toporikn", "",300));
        donateList.add(new Donatee(214, "НОВОГОДНЯЯ ПАЛОЧКА", "", "aks_palochka", "",300));
        donateList.add(new Donatee(215, "ОЧКИ-СЕРДЕЧКИ", "", "aks_love", "",300));
        donateList.add(new Donatee(216, "РЮКЗАК 'КОТИК'", "", "aks_kotiks", "",300));
        donateList.add(new Donatee(217, "РЮКЗАК 'САНТА-КЛАУСА'", "", "aks_dedmaroz", "",300));
        donateList.add(new Donatee(218, "НОВОГОДНЯЯ ШАПКА", "", "aks_shapkanovo", "",300));
        donateList.add(new Donatee(219, "ОЧКИ", "", "aks_ochkiochki", "",300));
        donateList.add(new Donatee(220, "ОЧКИ ПЛАМЯ", "", "aks_plamyaochki", "",300));
        donateList.add(new Donatee(221, "ПРЯМЫЕ ОЧКИ", "", "aks_pryamiochki", "",300));
        donateList.add(new Donatee(222, "ШАПКА ГНОМА", "", "aks_shapkagnom", "",300));
        donateList.add(new Donatee(223, "ГРИНЧ", "", "aks_grinch", "",300));
        donateList.add(new Donatee(224, "ОЧКИ", "", "aks_ochkiobixni", "",300));
        donateList.add(new Donatee(225, "ПРЯМЫЕ ОЧКИ", "", "aks_asdas", "",300));
        donateList.add(new Donatee(226, "ОЧКИ", "", "aks_pizdec", "",300));
        donateList.add(new Donatee(227, "ОЧКИ", "", "aks_yazaebalca", "",300));
        donateList.add(new Donatee(228, "КРИВЫЕ ОЧКИ", "", "aks_hui", "",300));
        donateList.add(new Donatee(229, "ШЛЯПА ВЕДЬМЫ", "", "aks_nigers", "",300));
        donateList.add(new Donatee(230, "ШЛЯПА С ПРИВЕДЕНИЕМ", "", "aks_kranin", "",300));
        donateList.add(new Donatee(231, "ШЛЯПА С ПАУЧКОМ", "", "aks_avrora", "",300));
        donateList.add(new Donatee(232, "ШЛЯПА КОРИЧНЕВАЯ", "", "aks_lovejava", "",300));
        donateList.add(new Donatee(233, "ШЛЯПА ВЕДЬМЫ", "", "aks_edgar", "",300));
        donateList.add(new Donatee(234, "ШЛЯПА ВЕДЬМЫ", "", "aks_reytiz", "",300));
        donateList.add(new Donatee(235, "КЕПКА СКУБИ", "", "aks_yapokakal", "",300));
        donateList.add(new Donatee(236, "ШЛЯПА ПОТТЕРА", "", "aks_helo",  "", 300));
        donateList.add(new Donatee(237, "НЕОНОВАЯ МАСКА", "", "aks_a", "",300));
        donateList.add(new Donatee(238, "НЕОНОВАЯ МАСКА", "", "aks_b", "",300));
        donateList.add(new Donatee(239, "НЕОНОВАЯ МАСКА", "", "aks_c", "",300));
        donateList.add(new Donatee(240, "НЕОНОВАЯ МАСКА", "", "aks_f", "",300));
        donateList.add(new Donatee(241, "НЕОНОВАЯ МАСКА", "", "aks_g", "",300));
        donateList.add(new Donatee(242, "ЖЕЛЕЗНАЯ КОСА", "", "aks_h", "",300));
        donateList.add(new Donatee(243, "КРАСНАЯ КОСА", "", "aks_z", "",300));
        donateList.add(new Donatee(244, "РЮКЗАК FNAG", "", "aks_y", "",300));
        donateList.add(new Donatee(245, "РЮКЗАК СКУБИ", "", "aks_m", "",300));
        donateList.add(new Donatee(246, "МАСКА ДАЛИ", "", "aks_d", "",300));
        donateList.add(new Donatee(247, "МАСКА ДЖЕЙСОНА", "", "aks_di", "",300));
        donateList.add(new Donatee(248, "МАСКА ВЕДЬМЫ", "", "aks_dia", "",300));
        donateList.add(new Donatee(249, "МАСКА ПИЛЫ", "", "aks_dias", "",300));
        donateList.add(new Donatee(250, "МАСКА КРУГА", "", "aks_k", "",300));
        donateList.add(new Donatee(251, "МАСКА ТРЕУГОЛЬНИКА", "", "aks_ka", "",300));
        donateList.add(new Donatee(252, "МАСКА КВАДРАТА", "", "aks_kas", "",300));
        donateList.add(new Donatee(253, "МАСКА ВЕДУЩЕГО", "", "aks_kash", "",300));
        donateList.add(new Donatee(254, "МЕТЛА", "", "aks_kasha", "",300));
        setDonateRecycler(donateList);
        autoRecycler.setVisibility(View.VISIBLE);
        back.setVisibility(View.VISIBLE);
        autooo = 1;
    }

    public  void show_uniq() {
        close_auto();
        List<Donatee> donateList = new ArrayList<>();
        donateList.add(new Donatee(255, "ВАЗ", "2170 (ППС)", "auto_priora", "",20000));
        donateList.add(new Donatee(256, "ГАЗ", "ТИГР", "auto_tigr", "",30000));
        donateList.add(new Donatee(257, "VOLKSWAGEN", "Polo (ППС)", "auto_polo","", 35000));
        donateList.add(new Donatee(258, "BMW", "M5 F90 (ППС)", "auto_bmwf90", "",50000));
        setDonateRecycler(donateList);
        autoRecycler.setVisibility(View.VISIBLE);
        back.setVisibility(View.VISIBLE);
        autooo = 1;
    }

    public void buy_carpodt(int cost, int id) {
        this.carcost = cost;
        this.carid = id;
        autooo = 1;
        podt_don.setVisibility(View.VISIBLE);
        costpodtusl.setText(cost + " BC?");
    }

    public void GetCarName(String name) {
        this.CarName = name;
    }
    public String getNameAuto() {
        return CarName;
    }

    public void show_actions() {

        //List<Actions> actionList = new ArrayList<>();
        //actionList.add(new Actions(28, "ДЛЯ ВАС", "Nissan", "auto_skyline", 327));
        //actionList.add(new Actions(54, "АКЦИЯ", "Cadilac", "auto_kadilac", 3300));

        ActionsRecyclerJson.setHasFixedSize(true);
        LinearLayoutManager layoutManager = new LinearLayoutManager(activity, LinearLayoutManager.HORIZONTAL, false);
        ActionsRecyclerJson.setLayoutManager(layoutManager);


        this.alist = Lists.alist;
        actionsAdapter = new ActionsAdapter(activity, this.alist);
        ActionsRecyclerJson.setAdapter(actionsAdapter);

        //setActionRecycler(actionList);
        ActionsRecyclerJson.setVisibility(View.VISIBLE);
    }



}