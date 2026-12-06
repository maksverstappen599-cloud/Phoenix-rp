package com.blackrussia.launcher.other;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiService {
    // Прямая ссылка Dropbox на архив кеша PHOENIX RP. Файл скачивается под именем cache.zip.
    public static final String CACHE_DOWNLOAD_URL = "https://www.dropbox.com/scl/fi/wpae7n95enu5geau62nbh/BlackRussia.zip?rlkey=pscvvgnuqldzdwnt3q8bshi34&st=dn5rt8ih&dl=1";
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
