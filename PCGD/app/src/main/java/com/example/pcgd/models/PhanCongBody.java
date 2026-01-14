package com.example.pcgd.models;

import com.google.gson.annotations.SerializedName;

public class PhanCongBody {

    @SerializedName("maLop")
    public String maLop;

    @SerializedName("maMH")
    public String maMH;

    @SerializedName("maGV")
    public String maGV;
    public PhanCongBody() {}
    public PhanCongBody(String maLop, String maMH, String maGV) {
        this.maLop = maLop;
        this.maMH  = maMH;
        this.maGV  = maGV;
    }
}
