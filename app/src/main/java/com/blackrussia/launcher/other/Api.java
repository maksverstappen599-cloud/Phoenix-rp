package com.blackrussia.launcher.other;

import static java.lang.String.valueOf;


/*

         - Project made by Weikton (vk.com/ne.weikton)

*/

import com.blackrussia.launcher.model.News;

import java.util.ArrayList;
import retrofit2.Call;
import retrofit2.http.GET;

public interface Api {

    String apulink = "https://firavius.github.io/mighty.online/api.json";

    @GET(apulink)
    Call<Links> getLinks();
}
