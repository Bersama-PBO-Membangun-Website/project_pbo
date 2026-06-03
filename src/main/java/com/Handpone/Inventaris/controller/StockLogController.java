package com.Handpone.Inventaris.controller;

import java.time.LocalDateTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.Handpone.Inventaris.activity.StockActivity;
import com.Handpone.Inventaris.activity.StockInActivity;
import com.Handpone.Inventaris.activity.StockOutActivity;
import com.Handpone.Inventaris.entity.Smartphone;
import com.Handpone.Inventaris.entity.StockLog;
import com.Handpone.Inventaris.repository.SmartphoneRepository;
import com.Handpone.Inventaris.repository.StockLogRepository;

import jakarta.transaction.Transactional;

@Controller
public class StockLogController {

    private final StockLogRepository stockLogRepository;
    private final SmartphoneRepository smartphoneRepository;

    public StockLogController(StockLogRepository stockLogRepository,
                              SmartphoneRepository smartphoneRepository) {
        this.stockLogRepository = stockLogRepository;
        this.smartphoneRepository = smartphoneRepository;
    }

    @GetMapping("/stock-log")
    public String stockLogPage(Model model) {
        model.addAttribute("logs", stockLogRepository.findAllByOrderByTanggalDesc());
        model.addAttribute("smartphones", smartphoneRepository.findAll());
        return "stock-log";
    }

    @Transactional
    @PostMapping("/stock-log/add")
    public String addStockLog(@RequestParam Long smartphoneId,
                              @RequestParam String jenis,
                              @RequestParam Integer jumlah,
                              @RequestParam(required = false) String keterangan,
                              RedirectAttributes redirectAttributes) {

        Smartphone smartphone = smartphoneRepository.findById(smartphoneId)
                .orElseThrow(() -> new RuntimeException("Smartphone tidak ditemukan"));

        if (jumlah == null || jumlah <= 0) {
            redirectAttributes.addFlashAttribute("error", "Jumlah barang harus lebih dari 0!");
            return "redirect:/stock-log";
        }

        int stokSekarang = smartphone.getStok() == null ? 0 : smartphone.getStok();

        StockActivity activity;

        if (jenis.equalsIgnoreCase("MASUK")) {
            smartphone.setStok(stokSekarang + jumlah);
            Smartphone updated = smartphoneRepository.save(smartphone);

            activity = new StockInActivity(updated, jumlah, keterangan);

        } else if (jenis.equalsIgnoreCase("KELUAR")) {
            if (stokSekarang < jumlah) {
                redirectAttributes.addFlashAttribute("error", "Stok tidak cukup untuk barang keluar!");
                return "redirect:/stock-log";
            }

            smartphone.setStok(stokSekarang - jumlah);
            Smartphone updated = smartphoneRepository.save(smartphone);

            activity = new StockOutActivity(updated, jumlah, keterangan);

        } else {
            redirectAttributes.addFlashAttribute("error", "Jenis log tidak valid!");
            return "redirect:/stock-log";
        }

        simpanLog(activity);

        redirectAttributes.addFlashAttribute("success", "Riwayat stok berhasil disimpan!");
        return "redirect:/stock-log";
    }

    @PostMapping("/stock-log/delete/{id}")
    public String deleteStockLog(@PathVariable Long id,
                                 RedirectAttributes redirectAttributes) {
        stockLogRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Riwayat stok berhasil dihapus!");
        return "redirect:/stock-log";
    }

    private void simpanLog(StockActivity activity) {
        StockLog log = new StockLog();
        log.setSmartphone(activity.getSmartphone());
        log.setJenis(activity.getJenis());
        log.setJumlah(activity.getJumlah());

        if (activity.getKeterangan() == null || activity.getKeterangan().trim().isEmpty()) {
            log.setKeterangan(activity.getDeskripsi());
        } else {
            log.setKeterangan(activity.getKeterangan() + " | " + activity.getDeskripsi());
        }

        log.setTanggal(LocalDateTime.now());

        stockLogRepository.save(log);
    }
}