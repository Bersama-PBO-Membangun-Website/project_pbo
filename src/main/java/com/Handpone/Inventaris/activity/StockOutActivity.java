package com.Handpone.Inventaris.activity;

import com.Handpone.Inventaris.entity.Smartphone;

public class StockOutActivity extends StockActivity {

    public StockOutActivity(Smartphone smartphone, Integer jumlah, String keterangan) {
        super(smartphone, jumlah, keterangan);
    }

    @Override
    public String getJenis() {
        return "KELUAR";
    }

    @Override
    public String getDeskripsi() {
        return "Barang keluar: "
                + getSmartphone().getMerek()
                + " "
                + getSmartphone().getType()
                + " sebanyak "
                + getJumlah()
                + " item.";
    }
}