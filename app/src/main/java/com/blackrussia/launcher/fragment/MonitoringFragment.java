package com.blackrussia.launcher.fragment;

import static com.blackrussia.launcher.adapter.ServersAdapter.name;

import android.os.Bundle;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;

import androidx.fragment.app.Fragment;

import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.Animation;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;

import java.util.ArrayList;

import com.blackrussia.game.R;
import com.blackrussia.launcher.adapter.NewsAdapter;
import com.blackrussia.launcher.model.News;
import com.blackrussia.launcher.other.Lists;

import com.blackrussia.launcher.adapter.ServersAdapter;
import com.blackrussia.launcher.model.Servers;

import com.google.firebase.database.*;

public class MonitoringFragment extends Fragment {
	
	RecyclerView recyclerNews;
	DatabaseReference databaseNews;
	NewsAdapter newsAdapter;
	ArrayList<News> nlist;
	
	RecyclerView recyclerServers;
	DatabaseReference databaseServers;
	ServersAdapter serversAdapter;
	ArrayList<Servers> slist;
	public static TextView serverss;
	public static boolean isUse;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
		View inflate = inflater.inflate(R.layout.fragment_monitoring, container, false);
    	Animation animation = AnimationUtils.loadAnimation(getActivity(), R.anim.button_click);
		serverss = inflate.findViewById(R.id.servets);
	    recyclerNews = inflate.findViewById(R.id.newsRV);
		recyclerNews.setHasFixedSize(true);
		LinearLayoutManager layoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false);
		recyclerNews.setLayoutManager(layoutManager);
		if(!isUse) {
		}else{
			serverss.setText("Наши сервера"+"     "+"Выбран сервер: " + name);
		}
		
		this.nlist = Lists.nlist;
		newsAdapter = new NewsAdapter(getContext(), this.nlist);
		recyclerNews.setAdapter(newsAdapter);
		
		recyclerServers = inflate.findViewById(R.id.ourServersRV);
		recyclerServers.setHasFixedSize(true);
		LinearLayoutManager layoutManagerr = new LinearLayoutManager(getActivity());
		recyclerServers.setLayoutManager(layoutManagerr);
		
		this.slist = Lists.slist;
		serversAdapter = new ServersAdapter(getContext(), this.slist);
		recyclerServers.setAdapter(serversAdapter);
		
        return inflate;
    }
}