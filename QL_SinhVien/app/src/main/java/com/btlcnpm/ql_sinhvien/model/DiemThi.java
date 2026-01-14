package com.btlcnpm.ql_sinhvien.model;
import com.google.gson.annotations.SerializedName;

public class DiemThi {
    @SerializedName("maSV") public String maSV;
    @SerializedName("maMH") public String maMH;
    @SerializedName("hoTen") public String hoTen;
    @SerializedName("tenMon") public String tenMon;
    @SerializedName("diemLan1") public Double diemLan1;
    @SerializedName("diemLan2") public Double diemLan2;

    // Constructor dùng để gửi dữ liệu lên server
    public DiemThi(String maSV, String maMH, Double diemLan1, Double diemLan2) {
        this.maSV = maSV;
        this.maMH = maMH;
        this.diemLan1 = diemLan1;
        this.diemLan2 = diemLan2;
    }

    // Hàm hiển thị lên ListView
    @Override
    public String toString() {
        return hoTen + " (" + maSV + ")\nĐiểm: " + diemLan1 + " - " + diemLan2;
    }
}