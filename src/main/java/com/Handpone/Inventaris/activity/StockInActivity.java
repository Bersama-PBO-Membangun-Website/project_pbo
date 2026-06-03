package com.Handpone.Inventaris.activity;

import com.Handpone.Inventaris.entity.Smartphone;

public class StockInActivity extends StockActivity {

    public StockInActivity(Smartphone smartphone, Integer jumlah, String keterangan) {
        super(smartphone, jumlah, keterangan);
    }

    @Override
    public String getJenis() {
        return "MASUK";
    }

    @Override
    public String getDeskripsi() {
        return "Barang masuk: "
                + getSmartphone().getMerek()
                + " "
                + getSmartphone().getType()
                + " sebanyak "
                + getJumlah()
                + " item.";
    }
}