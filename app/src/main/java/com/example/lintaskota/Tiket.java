package com.example.lintaskota;

public class Tiket {
    private String rute, tanggal, waktu, status;

    public Tiket(String rute, String tanggal, String waktu, String status) {
        this.rute = rute;
        this.tanggal = tanggal;
        this.waktu = waktu;
        this.status = status;
    }

    public String getRute() { return rute; }
    public String getTanggal() { return tanggal; }
    public String getWaktu() { return waktu; }
    public String getStatus() { return status; }
}