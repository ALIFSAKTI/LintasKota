package com.example.lintaskota;

public class RiwayatModel {
    private String id;
    private String asal;
    private String tujuan;
    private String tanggal;
    private String jam;
    private String status;

    public RiwayatModel(String id, String asal, String tujuan, String tanggal, String jam, String status) {
        this.id = id;
        this.asal = asal;
        this.tujuan = tujuan;
        this.tanggal = tanggal;
        this.jam = jam;
        this.status = status;
    }

    public String getId() { return id; }
    public String getAsal() { return asal; }
    public String getTujuan() { return tujuan; }
    public String getTanggal() { return tanggal; }
    public String getJam() { return jam; }
    public String getStatus() { return status; }
}