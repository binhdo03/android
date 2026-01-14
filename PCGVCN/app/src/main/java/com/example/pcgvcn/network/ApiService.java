package com.example.pcgvcn.network;

import com.example.pcgvcn.models.GiaoVien;
import com.example.pcgvcn.models.PhanCongChuNhiemItem;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiService {

    // Danh sách phân công GVCN
    @GET("api/PhanCongChuNhiem")
    Call<List<PhanCongChuNhiemItem>> getPhanCongChuNhiem();

    // Cập nhật phân công (query params)
    @POST("api/PhanCongChuNhiem")
    Call<Void> postPhanCongChuNhiem(
            @Query("maLop") String maLop,
            @Query("maGV") String maGV
    );

    // ✅ ĐÚNG: Lấy danh sách giáo viên
    @GET("api/GiaoVien")
    Call<List<GiaoVien>> getAllGiaoVien();
}
