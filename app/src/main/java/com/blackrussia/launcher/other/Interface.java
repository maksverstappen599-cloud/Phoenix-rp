package com.blackrussia.launcher.other;

import com.blackrussia.game.gui.models.Actions;
import com.blackrussia.launcher.model.News;
import com.blackrussia.launcher.model.Servers;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface Interface {

    @GET("https://www.dropbox.com/scl/fi/sm6mc161ev6e2z8tb8nu8/servers.json?rlkey=tbpd5ylk21d9bpz665h28j293&dl=1")
    Call<List<Servers>> getServers();

    @GET("http://wh3606.web3.maze-host.ru/zakazi/35/stories.json")
    Call<List<News>> getNews();

    @GET("https://insilio-rp.online/univ/donate.json")
    Call<List<Actions>> getActions();
    /*@GET("http://wh3606.web3.maze-host.ru/donate.json")
    Call<List<Pass>> getPass();*/
}
