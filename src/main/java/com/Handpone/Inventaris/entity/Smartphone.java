package com.Handpone.Inventaris.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "smartphone")
public class Smartphone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String merek;

    private String type;

    private Integer storage;

    private Integer ram;

    private Integer gaming;

    @Column(name = "refresh_rate")
    private Integer refreshRate;

    private Integer harga;

    private Integer stok;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public Smartphone() {
    }

    @PrePersist
    public void prePersist() {
        LocalDateTime now = LocalDateTime.now();

        if (createdAt == null) {
            createdAt = now;
        }

        if (updatedAt == null) {
            updatedAt = now;
        }

        if (stok == null) {
            stok = 0;
        }
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getMerek() {
        return merek;
    }

    public String getType() {
        return type;
    }

    public Integer getStorage() {
        return storage;
    }

    public Integer getRam() {
        return ram;
    }

    public Integer getGaming() {
        return gaming;
    }

    public Integer getRefreshRate() {
        return refreshRate;
    }

    public Integer getHarga() {
        return harga;
    }

    public Integer getStok() {
        return stok;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setMerek(String merek) {
        this.merek = merek;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setStorage(Integer storage) {
        this.storage = storage;
    }

    public void setRam(Integer ram) {
        this.ram = ram;
    }

    public void setGaming(Integer gaming) {
        this.gaming = gaming;
    }

    public void setRefreshRate(Integer refreshRate) {
        this.refreshRate = refreshRate;
    }

    public void setHarga(Integer harga) {
        this.harga = harga;
    }

    public void setStok(Integer stok) {
        this.stok = stok;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}