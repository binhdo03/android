package com.example.pcgd.models;

import com.google.gson.annotations.SerializedName;

public class GiaoVien {

    @SerializedName("maGV")
    public String maGV;

    @SerializedName("hoten")   // 👈 QUAN TRỌNG NHẤT
    public String tenGV;

    @Override
    public String toString() {
        return tenGV;
    }
}
