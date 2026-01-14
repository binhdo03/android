package com.example.qlgv.network;

import com.example.qlgv.models.GiaoVien;
import com.example.qlgv.models.GiaoVienRequest;
import com.example.qlgv.models.Khoa;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface ApiService {

    // ===== KHOA =====
    @GET("api/Khoa")
    Call<List<Khoa>> getAllKhoa();

    @POST("api/Khoa")
    Call<Object> addKhoa(@Body Khoa khoa);

    // ===== GIAO VIEN =====
    @GET("api/GiaoVien")
    Call<List<GiaoVien>> getAllGiaoVien();

    @POST("api/GiaoVien")
    Call<Object> addGiaoVien(@Body GiaoVienRequest body);

    @PUT("api/GiaoVien/{id}")
    Call<Object> updateGiaoVien(
            @Path("id") int id,
            @Body GiaoVienRequest body
    );

    @DELETE("api/GiaoVien/{id}")
    Call<Object> deleteGiaoVien(@Path("id") int id);
}
