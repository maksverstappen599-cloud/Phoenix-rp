package com.blackrussia.launcher.other;

import com.google.gson.annotations.SerializedName;
import com.blackrussia.game.BuildConfig;

public class Links {

  /*  @SerializedName("port")
    private int port;

    @SerializedName("host")
    private String host;*/

    @SerializedName("URL_GAME_FILES")
    private String URL_GAME_FILES;

    @SerializedName("URL_CLIENT")
    private String URL_CLIENT;

    @SerializedName("game")
    private Integer game;

    @SerializedName("client")
    private Integer client;
    
    public Links() { }
    public final String getUrlFiles() {
        return URL_GAME_FILES;
    }
    public final String getUrlClient() {
        return URL_CLIENT;
    }

    public final Integer getUpdateVersion() {
        return game;
    }

    public final Integer getClientVersion() {
        return client;
    }

   /* public final String getHost() {
        return host;
    }
    public final int getPort() {
        return port;
    }*/
}
