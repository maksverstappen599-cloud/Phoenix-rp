package com.blackrussia.game.gui;

import android.app.Activity;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;

import com.blackrussia.game.R;
import com.blackrussia.game.gui.util.Utils;
import com.nvidia.devtech.NvEventQueueActivity;

public class Taxi {
    public FrameLayout taxi_main;
    public TextView poezdki;
    public TextView dohot;
    public TextView summa;
    public TextView rassto;
    public TextView mark;
    public Button exit;
    public Button prinat;
    int zakazid;
    public Taxi(Activity aactivity)
    {
        taxi_main = aactivity.findViewById(R.id.taxi_main);
        poezdki = aactivity.findViewById(R.id.br_taxi_num);
        dohot = aactivity.findViewById(R.id.br_taxi_cash);
        summa = aactivity.findViewById(R.id.br_taxi_price);
        exit = aactivity.findViewById(R.id.br_taxi_close);
        prinat = aactivity.findViewById(R.id.br_taxi_accept);
        rassto = aactivity.findViewById(R.id.br_taxi_dist);
        mark = aactivity.findViewById(R.id.br_taxi_mark);
        Utils.HideLayout(taxi_main, false);
        exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Utils.HideLayout(taxi_main, true);
            }
        });
        prinat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Utils.HideLayout(taxi_main, true);
                NvEventQueueActivity.getInstance().clicktaxi(zakazid);
                NvEventQueueActivity.getInstance().showNotification(0, "Вы приняли заказ: "+ zakazid, 2,"","");
            }
        });
    }
    public void showt(int id, int num, int cash, int price, int rast, float marks)
    {
        poezdki.setText(String.format("Выполнено поездок за сегодня: "+ "%d", num));
        dohot.setText(String.format("Доход за сегодня: "+"%d", cash));
        summa.setText(String.format("%d", price));
        rassto.setText(String.format("Расстояние между точками: "+"%d"+" КМ", rast));
        mark.setText(String.format("%.1f", marks));
        Utils.ShowLayout(taxi_main, true);
        zakazid = id;
    }
}
