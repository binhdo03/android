package com.example.qllh.network;

import com.example.qllh.models.Lop;
import com.example.qllh.models.Nganh;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface ApiService {

    // =======================
    // LỚP HỌC
    // =======================

    // GET: Lấy danh sách lớp
    @GET("api/Lop")
    Call<List<Lop>> getAllLop();

    // POST: Thêm lớp mới
    @POST("api/Lop")
    Call<Void> addLop(@Body Lop lop);

    // PUT: Cập nhật lớp
    // id = maLop
    @PUT("api/Lop/{id}")
    Call<Void> updateLop(
            @Path("id") String maLop,
            @Body Lop lop
    );

    // DELETE: Xóa lớp
    // id = maLop
    @DELETE("api/Lop/{id}")
    Call<Void> deleteLop(@Path("id") String maLop);

    // =======================
    // NGÀNH (CHO SPINNER)
    // =======================

    // GET: Lấy danh sách ngành
    @GET("api/Lop/nganh")
    Call<List<Nganh>> getAllNganh();
}
