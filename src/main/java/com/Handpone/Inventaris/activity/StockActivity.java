package com.Handpone.Inventaris.activity;

import com.Handpone.Inventaris.entity.Smartphone;

public abstract class StockActivity {

    private Smartphone smartphone;
    private Integer jumlah;
    private String keterangan;

    public StockActivity(Smartphone smartphone, Integer jumlah, String keterangan) {
        this.smartphone = smartphone;
        this.jumlah = jumlah;
        this.keterangan = keterangan;
    }

    public abstract String getJenis();

    public abstract String getDeskripsi();

    public Smartphone getSmartphone() {
        return smartphone;
    }

    public Integer getJumlah() {
        return jumlah;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setSmartphone(Smartphone smartphone) {
        this.smartphone = smartphone;
    }

    public void setJumlah(Integer jumlah) {
        this.jumlah = jumlah;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }
}