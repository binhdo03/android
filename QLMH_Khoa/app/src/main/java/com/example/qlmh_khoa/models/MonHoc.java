package com.example.qlmh_khoa.models;


public class MonHoc {
    private String maMH;
    private String tenMon;
    private int soTinChi;

    public MonHoc() {}

    public MonHoc(String maMH, String tenMon, int soTinChi) {
        this.maMH = maMH;
        this.tenMon = tenMon;
        this.soTinChi = soTinChi;
    }

    public String getMaMH() {
        return maMH;
    }

    public void setMaMH(String maMH) {
        this.maMH = maMH;
    }

    public String getTenMon() {
        return tenMon;
    }

    public void setTenMon(String tenMon) {
        this.tenMon = tenMon;
    }

    public int getSoTinChi() {
        return soTinChi;
    }

    public void setSoTinChi(int soTinChi) {
        this.soTinChi = soTinChi;
    }
}
