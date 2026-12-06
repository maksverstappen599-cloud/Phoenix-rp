package com.blackrussia.game.gui.auth;

import android.app.Activity;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.blackrussia.game.R;
import com.blackrussia.game.gui.util.Utils;
import com.nvidia.devtech.NvEventQueueActivity;

public class SpawnSelectorBr {
    public Activity activity;
    public ConstraintLayout selectbr, tlast, tvokzl, torg, tgarage;
public ImageView org, vokzal, last, garage, house, orga, vokzala, lasta, garagea;
public Button voiti;
    public static int type = 0;

    public SpawnSelectorBr(Activity aactivity) {
        activity = aactivity;
        selectbr = aactivity.findViewById(R.id.selectbrspawn);
        tlast = aactivity.findViewById(R.id.testorga);
        torg = aactivity.findViewById(R.id.torga);
        tgarage = aactivity.findViewById(R.id.tgaragea);
        tvokzl = aactivity.findViewById(R.id.tvokzala);
        org = aactivity.findViewById(R.id.sorg);
        vokzal = aactivity.findViewById(R.id.svokzal);
        last = aactivity.findViewById(R.id.lastdis);
        garage = aactivity.findViewById(R.id.sgarage);
        house = aactivity.findViewById(R.id.shouse);
        voiti = aactivity.findViewById(R.id.spawnbtnbr);
        orga = aactivity.findViewById(R.id.sorga);
        vokzala = aactivity.findViewById(R.id.svokzala);
        lasta = aactivity.findViewById(R.id.slasta);
        garagea = aactivity.findViewById(R.id.sgaragea);
        Utils.HideLayout(selectbr, false);
        Utils.HideLayout(tlast, false);
        Utils.HideLayout(torg, false);
        Utils.HideLayout(tgarage, false);
        Utils.HideLayout(tvokzl, false);
        org.setOnClickListener( view -> {
            type = 1;
            Utils.HideLayout(tlast, true);
            Utils.ShowLayout(torg, true);
            Utils.HideLayout(tgarage, true);
            Utils.HideLayout(tvokzl, true);
            vokzal.setVisibility(View.VISIBLE);
            last.setVisibility(View.VISIBLE);
            garage.setVisibility(View.VISIBLE);
        });
        vokzal.setOnClickListener( view -> {
            type = 2;
            Utils.HideLayout(tlast, true);
            Utils.HideLayout(torg, true);
            Utils.HideLayout(tgarage, true);
            Utils.ShowLayout(tvokzl, true);
            org.setVisibility(View.VISIBLE);
            last.setVisibility(View.VISIBLE);
            garage.setVisibility(View.VISIBLE);
        });
        last.setOnClickListener( view -> {
            type = 3;
            Utils.ShowLayout(tlast, true);
            Utils.HideLayout(torg, true);
            Utils.HideLayout(tgarage, true);
            Utils.HideLayout(tvokzl, true);
            vokzal.setVisibility(View.VISIBLE);
            org.setVisibility(View.VISIBLE);
            garage.setVisibility(View.VISIBLE);
        });
        garage.setOnClickListener( view -> {
            type = 4;
            Utils.HideLayout(tlast, true);
            Utils.HideLayout(torg, true);
            Utils.ShowLayout(tgarage, true);
            Utils.HideLayout(tvokzl, true);
            vokzal.setVisibility(View.VISIBLE);
            last.setVisibility(View.VISIBLE);
            org.setVisibility(View.VISIBLE);
        });
        house.setOnClickListener( view -> {
            type = 5;
            Utils.HideLayout(tlast, true);
            Utils.HideLayout(torg, true);
            Utils.HideLayout(tgarage, true);
            Utils.HideLayout(tvokzl, true);
            vokzal.setVisibility(View.VISIBLE);
            last.setVisibility(View.VISIBLE);
            garage.setVisibility(View.VISIBLE);
            org.setVisibility(View.VISIBLE);
        });
        voiti.setOnClickListener( view -> {
            if(type == 0){
                view.startAnimation(AnimationUtils.loadAnimation(activity, R.anim.button_click));
                NvEventQueueActivity.getInstance().showNotification(2, "Выберите место", 2, "", "");
            }
            if(type == 1){
                NvEventQueueActivity.getInstance().showNotification(2, "Вы выбрали организацию", 2, "", "");
                view.startAnimation(AnimationUtils.loadAnimation(activity, R.anim.button_click));
                NvEventQueueActivity.getInstance().sendSpawnClick(0);
                Utils.HideLayout(selectbr, true);
            }
            if(type == 2){
                NvEventQueueActivity.getInstance().showNotification(2, "Вы выбрали вокзал", 2, "", "");
                view.startAnimation(AnimationUtils.loadAnimation(activity, R.anim.button_click));
                NvEventQueueActivity.getInstance().sendSpawnClick(1);
                Utils.HideLayout(selectbr, true);
            }
            if(type == 3){
                NvEventQueueActivity.getInstance().showNotification(2, "Вы выбрали место появление", 2, "", "");
                view.startAnimation(AnimationUtils.loadAnimation(activity, R.anim.button_click));
                NvEventQueueActivity.getInstance().sendSpawnClick(2);
                Utils.HideLayout(selectbr, true);
            }
            if(type == 4){
                NvEventQueueActivity.getInstance().showNotification(2, "Вы выбрали гараж", 2, "", "");
                view.startAnimation(AnimationUtils.loadAnimation(activity, R.anim.button_click));
                NvEventQueueActivity.getInstance().sendSpawnClick(3);
                Utils.HideLayout(selectbr, true);
            }
            if(type == 5){
                NvEventQueueActivity.getInstance().showNotification(2, "Вы выбрали дом", 2, "", "");
                view.startAnimation(AnimationUtils.loadAnimation(activity, R.anim.button_click));
                NvEventQueueActivity.getInstance().sendSpawnClick(4);
                Utils.HideLayout(selectbr, true);
            }
        });
        }

    public void showselect() {
        Utils.ShowLayout(selectbr, true);
    }

    public void hide(){
        Utils.HideLayout(selectbr, true);
    }
}
