package com.blackrussia.launcher.adapter;

import static com.blackrussia.launcher.fragment.MonitoringFragment.serverss;

import android.graphics.PorterDuff;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.animation.AnimationUtils;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import androidx.recyclerview.widget.RecyclerView;
import androidx.annotation.NonNull;

import com.blackrussia.game.R;
import com.blackrussia.game.gui.HudManager;
import com.blackrussia.launcher.fragment.MonitoringFragment;
import com.blackrussia.launcher.model.Servers;
import java.util.ArrayList;

import com.dinuscxj.progressbar.CircleProgressBar;

public class ServersAdapter extends RecyclerView.Adapter<ServersAdapter.ServersViewHolder> {
	Context context;
	
	ArrayList<Servers> slist;

	public static int сonnector;
	public static String name;
	public static boolean action;
	boolean isUse = false;
	public ServersAdapter(Context context, ArrayList<Servers> slist){
		 this.context = context;
		 this.slist = slist; 
	}

	@NonNull
	@Override
    public ServersViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_server, parent, false);
		return new ServersViewHolder(v); 
    }
  
    @Override
    public void onBindViewHolder(@NonNull ServersViewHolder holder, int position) {
        Servers servers = slist.get(position);
		holder.bearPaw.setColorFilter(Color.parseColor("#" + servers.getColor()),PorterDuff.Mode.SRC_ATOP);
		holder.people.setColorFilter(Color.parseColor("#" + servers.getColor()),PorterDuff.Mode.SRC_ATOP);
		if(!isUse) {
			holder.backColor.getBackground().setColorFilter(Color.parseColor("#" + servers.getColor()), PorterDuff.Mode.SRC_ATOP);
		}else{
			holder.backColor.setBackgroundColor(Color.BLUE);
		}
		holder.name.setText(servers.getname());
		holder.name.setTextColor(Color.parseColor("#" + servers.getColor()));
		holder.dopname.setText(servers.getDopname());
		holder.textonline.setText(Integer.toString(servers.getOnline()));
		holder.textmaxonline.setText(new String("/" + Integer.toString(servers.getmaxOnline())));
	    holder.progressBar.setProgressStartColor(Color.parseColor("#" + servers.getColor()));
		holder.progressBar.setProgressEndColor(Color.parseColor("#" + servers.getColor()));
		holder.progressBar.setProgress(servers.getOnline());
		holder.progressBar.setMax(servers.getmaxOnline());
		holder.container.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
				сonnector = servers.getСonnector();
				name = servers.getname();
				action = servers.getaction();
                view.startAnimation(AnimationUtils.loadAnimation(context, R.anim.button_click));
                Toast.makeText(context, "Вы выбрали сервер: " + name , 0).show();
				serverss.setText("Наши сервера"+"     "+"Выбран сервер: " + ServersAdapter.name);
				serverss.setTextColor(Color.parseColor("#" + servers.getColor()));
				MonitoringFragment.isUse = true;
            }
        });
    }

    @Override
    public int getItemCount() {
        return slist.size();
    }

    public static class ServersViewHolder extends RecyclerView.ViewHolder {
        
		FrameLayout container;
		CircleProgressBar progressBar; 
		ImageView x2,bearPaw, people;
		TextView name, dopname, textonline, textmaxonline;
		LinearLayout backColor; 
	    
        public ServersViewHolder(View itemView) {
            super(itemView);
            
		    name = itemView.findViewById(R.id.firstName);
			dopname = itemView.findViewById(R.id.secondName);
			progressBar = itemView.findViewById(R.id.progressBar);
			bearPaw = itemView.findViewById(R.id.bearPaw);
			x2 = itemView.findViewById(R.id.x2);
			people = itemView.findViewById(R.id.people);
			textonline = itemView.findViewById(R.id.online);
			textmaxonline = itemView.findViewById(R.id.onlineTotal);
			backColor = itemView.findViewById(R.id.backColor);
			container = itemView.findViewById(R.id.container);
        }
    }
	
}