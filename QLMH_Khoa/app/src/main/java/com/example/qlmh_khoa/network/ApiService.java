package com.example.qlmh_khoa.network;

import com.example.qlmh_khoa.models.Khoa;
import com.example.qlmh_khoa.models.MonHoc;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.*;

public interface ApiService {

    // ===== MÔN HỌC =====
    @GET("api/MonHoc")
    Call<List<MonHoc>> getMonHoc();

    @POST("api/MonHoc")
    Call<Void> addMonHoc(@Body MonHoc monHoc);

    @PUT("api/MonHoc/{id}")
    Call<Void> updateMonHoc(
            @Path("id") String maMH,
            @Body MonHoc monHoc
    );

    @DELETE("api/MonHoc/{id}")
    Call<Void> deleteMonHoc(@Path("id") String maMH);


    // ===== KHOA =====
    @GET("api/Khoa")
    Call<List<Khoa>> getKhoa();

    @POST("api/Khoa")
    Call<Void> addKhoa(@Body Khoa khoa);

    @PUT("api/Khoa/{id}")
    Call<Void> updateKhoa(
            @Path("id") String maKhoa,
            @Body Khoa khoa
    );

    @DELETE("api/Khoa/{id}")
    Call<Void> deleteKhoa(@Path("id") String maKhoa);
}
