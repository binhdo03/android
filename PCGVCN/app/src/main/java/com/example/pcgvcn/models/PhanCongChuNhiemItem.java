package com.example.pcgvcn.models;


import com.google.gson.annotations.SerializedName;

public class PhanCongChuNhiemItem {
    @SerializedName("maLop")
    private String maLop;

    @SerializedName("tenLop")
    private String tenLop;

    @SerializedName("maGV")
    private String maGV; // có thể null

    @SerializedName("tenGV")
    private String tenGV;

    @SerializedName("ngayBatDau")
    private String ngayBatDau;

    public String getMaLop() { return maLop; }
    public String getTenLop() { return tenLop; }
    public String getMaGV() { return maGV; }
    public String getTenGV() { return tenGV; }
    public String getNgayBatDau() { return ngayBatDau; }
}
