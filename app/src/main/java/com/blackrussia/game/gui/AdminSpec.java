package com.blackrussia.game.gui;

import android.app.Activity;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.blackrussia.game.R;
import com.blackrussia.game.gui.util.Utils;
import com.nvidia.devtech.NvEventQueueActivity;

public class AdminSpec {
    public ConstraintLayout spec_main, adm_btn, spec_button;
    public Button exit, ban, slap, warn, jain, kick, mute, spshow, sphide;

    public TextView playername;

    int id;

    int open = 0;

    public AdminSpec(Activity aactivity){
        spec_main = aactivity.findViewById(R.id.admin_spec_main);
        spec_button = aactivity.findViewById(R.id.spbutton);
        adm_btn = aactivity.findViewById(R.id.admin_button);
        exit = aactivity.findViewById(R.id.spexit);
        ban = aactivity.findViewById(R.id.spban);
        slap = aactivity.findViewById(R.id.spslap);
        warn = aactivity.findViewById(R.id.spwarn);
        jain = aactivity.findViewById(R.id.spjail);
        kick = aactivity.findViewById(R.id.spkick);
        mute = aactivity.findViewById(R.id.spmute);
        spshow = aactivity.findViewById(R.id.spopen);
        sphide = aactivity.findViewById(R.id.spopen2);
        playername = aactivity.findViewById(R.id.spplayerid);
        sphide.setVisibility(View.GONE);
        Utils.HideLayout(spec_main,false);
        Utils.HideLayout(adm_btn,false);
        playername.setVisibility(View.VISIBLE);

        exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                NvEventQueueActivity.getInstance().specclick(0, id);
                Utils.HideLayout(spec_main, true);
            }
        });
        ban.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                NvEventQueueActivity.getInstance().specclick(1, id);
            }
        });
        slap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                NvEventQueueActivity.getInstance().specclick(2, id);
            }
        });
        warn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                NvEventQueueActivity.getInstance().specclick(3, id);
            }
        });
        jain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                NvEventQueueActivity.getInstance().specclick(4, id);
            }
        });
        kick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                NvEventQueueActivity.getInstance().specclick(5, id);
            }
        });
        mute.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(AnimationUtils.loadAnimation(aactivity, R.anim.button_click));
                NvEventQueueActivity.getInstance().specclick(6, id);
            }
        });
        spshow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                spshow.setVisibility(View.GONE);
                sphide.setVisibility(View.VISIBLE);
                Utils.ShowLayout(adm_btn, true);
            }
        });
        sphide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                spshow.setVisibility(View.VISIBLE);
                sphide.setVisibility(View.GONE);
                Utils.HideLayout(adm_btn, true);
            }
        });
    }

    public void showspec(int toplayer){
        Utils.ShowLayout(spec_main, true);
        id = toplayer;
    }

    public void setname(String player_name){
        playername.setText(String.valueOf(player_name));
    }
}
