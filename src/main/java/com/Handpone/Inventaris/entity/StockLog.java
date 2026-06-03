package com.Handpone.Inventaris.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "stock_log")
public class StockLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String jenis;

    private Integer jumlah;

    private String keterangan;

    private LocalDateTime tanggal;

    @ManyToOne
    @JoinColumn(name = "smartphone_id", nullable = false)
    private Smartphone smartphone;

    public StockLog() {
    }

    public Long getId() {
        return id;
    }

    public String getJenis() {
        return jenis;
    }

    public Integer getJumlah() {
        return jumlah;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public LocalDateTime getTanggal() {
        return tanggal;
    }

    public Smartphone getSmartphone() {
        return smartphone;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    public void setJumlah(Integer jumlah) {
        this.jumlah = jumlah;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    public void setTanggal(LocalDateTime tanggal) {
        this.tanggal = tanggal;
    }

    public void setSmartphone(Smartphone smartphone) {
        this.smartphone = smartphone;
    }
}