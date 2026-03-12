package com.example.hmhospital;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {
    // Change this IP if you are testing on a real physical phone!
    private static final String BASE_URL = "http://192.168.100.60:8080/api/";
    private static Retrofit retrofit = null;

    public static ApiService getApi() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create()) // Automatically converts Java to JSON
                    .build();
        }
        return retrofit.create(ApiService.class);
    }
}