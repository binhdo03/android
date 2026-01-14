package com.example.pcgd.network;



import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {

    private static Retrofit retrofit;

    private static final String BASE_URL =
            "https://nguyenha-001-site1.ltempurl.com/";

    public static Retrofit getInstance() {
        if (retrofit == null) {

            // LOG REQUEST / RESPONSE (rất cần khi debug)
            HttpLoggingInterceptor log =
                    new HttpLoggingInterceptor();
            log.setLevel(HttpLoggingInterceptor.Level.BODY);

            OkHttpClient client = new OkHttpClient.Builder()
                    .addInterceptor(log)
                    .build();

            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .client(client)
                    .addConverterFactory(
                            GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }
}
