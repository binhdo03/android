package com.btlcnpm.ql_sinhvien.model;

import com.google.gson.annotations.SerializedName;

public class SinhVien {

    public SinhVien() {}

    @SerializedName("maSV")
    private String maSV;

    @SerializedName("hodem")
    private String hoDem;

    @SerializedName("ten")
    private String ten;

    @SerializedName("ngaySinh")
    private String ngaySinh;   // ISO string

    @SerializedName("gioiTinh")
    private Boolean gioiTinh;

    @SerializedName("maLop")
    private String maLop;

    @SerializedName("tenLop")
    private String tenLop;

    @SerializedName("anh")
    private String anh;

    // ===== GETTER / SETTER =====

    public String getMaSV() { return maSV; }
    public void setMaSV(String maSV) { this.maSV = maSV; }

    public String getHoDem() { return hoDem; }
    public void setHoDem(String hoDem) { this.hoDem = hoDem; }

    public String getTen() { return ten; }
    public void setTen(String ten) { this.ten = ten; }

    public String getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(String ngaySinh) { this.ngaySinh = ngaySinh; }

    public Boolean getGioiTinh() { return gioiTinh; }
    public void setGioiTinh(Boolean gioiTinh) { this.gioiTinh = gioiTinh; }

    public String getMaLop() { return maLop; }
    public void setMaLop(String maLop) { this.maLop = maLop; }

    public String getTenLop() { return tenLop; }
    public void setTenLop(String tenLop) { this.tenLop = tenLop; }

    public String getAnh() { return anh; }
    public void setAnh(String anh) { this.anh = anh; }

    // tiện hiển thị
    public String getHoTen() {
        return hoDem + " " + ten;
    }
}
