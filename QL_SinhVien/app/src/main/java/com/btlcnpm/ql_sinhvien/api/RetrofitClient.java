package com.btlcnpm.ql_sinhvien.api;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {

    // --- CẤU HÌNH ĐỊA CHỈ IP Ở ĐÂY ---
    // 1. Nếu chạy Máy ảo Android (Emulator):
//    private static final String BASE_URL = "http://192.168.137.1:5171/";

    // 2. Nếu chạy Điện thoại thật (dùng IP máy tính của bạn):
    private static final String BASE_URL = "https://nguyenha-001-site1.ltempurl.com/";
    // ----------------------------------

    private static Retrofit retrofit = null;

    // Hàm lấy instance duy nhất (Singleton)
    public static ApiService getApiService() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create()) // Tự động đổi JSON sang Java
                    .build();
        }
        return retrofit.create(com.btlcnpm.ql_sinhvien.api.ApiService.class);
    }
}