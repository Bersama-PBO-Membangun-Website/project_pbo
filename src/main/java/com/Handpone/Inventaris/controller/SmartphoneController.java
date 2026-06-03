package com.Handpone.Inventaris.controller;

import java.time.LocalDateTime;
import java.util.Arrays;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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
public class SmartphoneController {

    private final SmartphoneRepository smartphoneRepository;
    private final StockLogRepository stockLogRepository;

    private final String[] opsiSorting = {
            "terbaru",
            "diubah_terakhir",
            "merek_az",
            "merek_za",
            "harga_termurah",
            "harga_termahal",
            "stok_terbanyak",
            "stok_tersedikit"
    };

    public SmartphoneController(SmartphoneRepository smartphoneRepository,
                                StockLogRepository stockLogRepository) {
        this.smartphoneRepository = smartphoneRepository;
        this.stockLogRepository = stockLogRepository;
    }

    @GetMapping({"/smartphone"})
    public String index(@RequestParam(defaultValue = "0") int page,
                        @RequestParam(defaultValue = "") String keyword,
                        @RequestParam(defaultValue = "terbaru") String sort,
                        Model model) {

        int pageSize = 50;

        if (page < 0) {
            page = 0;
        }

        if (!isSortValid(sort)) {
            sort = "terbaru";
        }

        Sort sorting = getSorting(sort);
        Pageable pageable = PageRequest.of(page, pageSize, sorting);

        Page<Smartphone> smartphonePage;

        if (keyword != null && !keyword.trim().isEmpty()) {
            smartphonePage = smartphoneRepository.searchSmartphones(keyword.trim(), pageable);
        } else {
            smartphonePage = smartphoneRepository.findAll(pageable);
        }

        model.addAttribute("smartphones", smartphonePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", smartphonePage.getTotalPages());
        model.addAttribute("totalItems", smartphonePage.getTotalElements());
        model.addAttribute("keyword", keyword);
        model.addAttribute("sort", sort);

        return "index";
    }

    private boolean isSortValid(String sort) {
        return Arrays.asList(opsiSorting).contains(sort);
    }

    private Sort getSorting(String sort) {
        switch (sort) {
            case "diubah_terakhir":
                return Sort.by("updatedAt").descending();

            case "merek_az":
                return Sort.by("merek").ascending();

            case "merek_za":
                return Sort.by("merek").descending();

            case "harga_termurah":
                return Sort.by("harga").ascending();

            case "harga_termahal":
                return Sort.by("harga").descending();

            case "stok_terbanyak":
                return Sort.by("stok").descending();

            case "stok_tersedikit":
                return Sort.by("stok").ascending();

            case "terbaru":
            default:
                return Sort.by("createdAt").descending();
        }
    }

    @Transactional
    @PostMapping("/smartphone/add")
    public String addSmartphone(@RequestParam String merek,
                                @RequestParam String type,
                                @RequestParam Integer storage,
                                @RequestParam Integer ram,
                                @RequestParam Integer gaming,
                                @RequestParam Integer refreshRate,
                                @RequestParam Integer harga,
                                @RequestParam Integer stok,
                                RedirectAttributes redirectAttributes) {

        Smartphone smartphone = new Smartphone();
        smartphone.setMerek(merek);
        smartphone.setType(type);
        smartphone.setStorage(storage);
        smartphone.setRam(ram);
        smartphone.setGaming(gaming);
        smartphone.setRefreshRate(refreshRate);
        smartphone.setHarga(harga);
        smartphone.setStok(stok == null ? 0 : stok);

        Smartphone saved = smartphoneRepository.save(smartphone);

        if (saved.getStok() != null && saved.getStok() > 0) {
            StockActivity activity = new StockInActivity(
                    saved,
                    saved.getStok(),
                    "Stok awal saat tambah barang"
            );

            simpanLog(activity);
        }

        redirectAttributes.addFlashAttribute("success", "Data smartphone berhasil ditambahkan!");
        return "redirect:/smartphone";
    }

    @Transactional
    @PostMapping("/smartphone/update/{id}")
    public String updateSmartphone(@PathVariable Long id,
                                   @RequestParam String merek,
                                   @RequestParam String type,
                                   @RequestParam Integer storage,
                                   @RequestParam Integer ram,
                                   @RequestParam Integer gaming,
                                   @RequestParam Integer refreshRate,
                                   @RequestParam Integer harga,
                                   @RequestParam Integer stok,
                                   RedirectAttributes redirectAttributes) {

        Smartphone existing = smartphoneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Data smartphone tidak ditemukan dengan ID: " + id));

        int stokLama = existing.getStok() == null ? 0 : existing.getStok();
        int stokBaru = stok == null ? 0 : stok;

        existing.setMerek(merek);
        existing.setType(type);
        existing.setStorage(storage);
        existing.setRam(ram);
        existing.setGaming(gaming);
        existing.setRefreshRate(refreshRate);
        existing.setHarga(harga);
        existing.setStok(stokBaru);

        Smartphone updated = smartphoneRepository.save(existing);

        if (stokBaru > stokLama) {
            int selisih = stokBaru - stokLama;

            StockActivity activity = new StockInActivity(
                    updated,
                    selisih,
                    "Stok bertambah dari edit inventory"
            );

            simpanLog(activity);

        } else if (stokBaru < stokLama) {
            int selisih = stokLama - stokBaru;

            StockActivity activity = new StockOutActivity(
                    updated,
                    selisih,
                    "Stok berkurang dari edit inventory"
            );

            simpanLog(activity);
        }

        redirectAttributes.addFlashAttribute("success", "Data smartphone berhasil diedit!");
        return "redirect:/smartphone";
    }

    @Transactional
    @PostMapping("/smartphone/checkout/{id}")
    public String checkoutSmartphone(@PathVariable Long id,
                                     @RequestParam Integer jumlah,
                                     @RequestParam(required = false) String keterangan,
                                     RedirectAttributes redirectAttributes) {

        Smartphone smartphone = smartphoneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Data smartphone tidak ditemukan dengan ID: " + id));

        if (jumlah == null || jumlah <= 0) {
            redirectAttributes.addFlashAttribute("error", "Jumlah checkout harus lebih dari 0!");
            return "redirect:/smartphone";
        }

        int stokSekarang = smartphone.getStok() == null ? 0 : smartphone.getStok();

        if (jumlah > stokSekarang) {
            redirectAttributes.addFlashAttribute("error", "Stok tidak cukup untuk checkout!");
            return "redirect:/smartphone";
        }

        smartphone.setStok(stokSekarang - jumlah);
        Smartphone updated = smartphoneRepository.save(smartphone);

        String ket = keterangan == null || keterangan.trim().isEmpty()
                ? "Checkout barang keluar gudang"
                : "Checkout: " + keterangan;

        StockActivity activity = new StockOutActivity(updated, jumlah, ket);

        simpanLog(activity);

        redirectAttributes.addFlashAttribute("success", "Checkout berhasil! Stok otomatis berkurang.");
        return "redirect:/smartphone";
    }

    @Transactional
    @PostMapping("/smartphone/delete/{id}")
    public String deleteSmartphone(@PathVariable Long id,
                                   RedirectAttributes redirectAttributes) {

        smartphoneRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Data smartphone berhasil dihapus!");
        return "redirect:/smartphone";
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