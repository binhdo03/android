package com.example.pcgd.network;

import com.example.pcgd.models.*;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ApiService {

    // ===================== MÔN HỌC =====================
    @GET("api/MonHoc")
    Call<List<MonHoc>> getMonHoc();

    // ===================== GIÁO VIÊN =====================
    @GET("api/GiaoVien")
    Call<List<GiaoVien>> getGiaoVien();

    // ===================== LỚP =====================
    @GET("api/Lop")
    Call<List<Lop>> getLop();

    // ===================== PHÂN CÔNG =====================
    @GET("api/PhanCongGiangDay")
    Call<List<PhanCong>> getPhanCong(@Query("maLop") String maLop);

    @POST("api/PhanCongGiangDay")
    Call<ResponseBody> savePhanCong(
            @Query("maLop") String maLop,
            @Query("maMH")  String maMH,
            @Query("maGV")  String maGV
    );


    @DELETE("api/PhanCongGiangDay")
    Call<ResponseBody> deletePhanCong(
            @Query("maLop") String maLop,
            @Query("maMH") String maMH
    );
}
