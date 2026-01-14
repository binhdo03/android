package com.example.pcgd.models;

public class MonHoc {
    public String maMH;
    public String tenMon;
    public int soTinChi;

    @Override
    public String toString() {
        return tenMon + " (" + soTinChi + " TC)";
    }
}
