package com.example.pcgvcn.models;

import com.google.gson.annotations.SerializedName;

public class GiaoVien {

    @SerializedName("maGV")
    private String maGV;

    @SerializedName("hoten")
    private String hoTen;

    // (Không bắt buộc, nhưng nên giữ nếu sau này dùng)
    @SerializedName("email")
    private String email;

    @SerializedName("maKhoa")
    private String maKhoa;

    public String getMaGV() {
        return maGV;
    }

    public String getHoTen() {
        return hoTen;
    }

    @Override
    public String toString() {
        // Spinner HIỂN THỊ TÊN GIÁO VIÊN
        return hoTen != null ? hoTen : "";
    }
}
