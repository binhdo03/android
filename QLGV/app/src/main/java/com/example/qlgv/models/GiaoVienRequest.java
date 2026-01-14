package com.example.qlgv.models;

public class GiaoVienRequest {

    private String maGV;
    private String hoTen;
    private String hocHam;
    private String hocVi;
    private String email;
    private String sdt;
    private String anh;
    private String maKhoa;
    private String tenKhoa;

    // 🔥 CONSTRUCTOR ĐÚNG
    public GiaoVienRequest(
            String maGV,
            String hoTen,
            String hocHam,
            String hocVi,
            String email,
            String sdt,
            String anh,
            String maKhoa,
            String tenKhoa
    ) {
        this.maGV = maGV;
        this.hoTen = hoTen;
        this.hocHam = hocHam;
        this.hocVi = hocVi;
        this.email = email;
        this.sdt = sdt;
        this.anh = anh;
        this.maKhoa = maKhoa;
        this.tenKhoa = tenKhoa;
    }
}
