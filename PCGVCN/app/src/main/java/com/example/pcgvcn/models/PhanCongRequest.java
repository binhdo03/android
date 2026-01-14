package com.example.pcgvcn.models;



public class PhanCongRequest {
    private String maLop;
    private String maGV;

    public PhanCongRequest(String maLop, String maGV) {
        this.maLop = maLop;
        this.maGV = maGV;
    }

    public String getMaLop() { return maLop; }
    public String getMaGV() { return maGV; }
}
