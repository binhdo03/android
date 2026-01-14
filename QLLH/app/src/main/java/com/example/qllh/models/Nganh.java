package com.example.qllh.models;

public class Nganh {
    private String maNganh;
    private String tenNganh;
    private String tenKhoa; // ✅ thêm

    public String getMaNganh() { return maNganh; }
    public void setMaNganh(String maNganh) { this.maNganh = maNganh; }

    public String getTenNganh() { return tenNganh; }
    public void setTenNganh(String tenNganh) { this.tenNganh = tenNganh; }

    public String getTenKhoa() { return tenKhoa; }
    public void setTenKhoa(String tenKhoa) { this.tenKhoa = tenKhoa; }

    @Override
    public String toString() {
        return tenNganh; // Spinner hiển thị tên ngành
    }
}
