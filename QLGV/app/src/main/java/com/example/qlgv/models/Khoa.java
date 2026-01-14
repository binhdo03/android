package com.example.qlgv.models;

public class Khoa {
    private String maKhoa;
    private String tenKhoa;

    public String getMaKhoa() { return maKhoa; }
    public String getTenKhoa() { return tenKhoa; }

    @Override
    public String toString() {
        return tenKhoa; // Spinner hiển thị tên khoa
    }
}
