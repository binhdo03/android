package com.btlcnpm.ql_sinhvien.api;

import com.btlcnpm.ql_sinhvien.model.DiemThi;
import com.btlcnpm.ql_sinhvien.model.SinhVien;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ApiService {

    // ===== SINH VIÊN =====
    @GET("api/SinhVien")
    Call<List<SinhVien>> getDanhSachSinhVien();

    @POST("api/SinhVien")
    Call<Void> themSinhVien(@Body SinhVien sinhVien);

    @PUT("api/SinhVien/{maSV}")
    Call<Void> capNhatSinhVien(
            @Path("maSV") String maSV,
            @Body SinhVien sinhVien
    );

    @DELETE("api/SinhVien/{maSV}")
    Call<Void> xoaSinhVien(@Path("maSV") String maSV);

    // ===== ĐIỂM THI =====

    // LẤY BẢNG ĐIỂM
    @GET("api/DiemThi")
    Call<List<DiemThi>> getBangDiem(
            @Query("lop") String lop,
            @Query("mon") String mon
    );

    // NHẬP / GỬI ĐIỂM LÊN SERVER
    @POST("api/DiemThi")
    Call<Void> nhapDiem(@Body DiemThi diemThi);
}
