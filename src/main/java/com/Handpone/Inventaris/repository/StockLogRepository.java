package com.Handpone.Inventaris.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Handpone.Inventaris.entity.StockLog;

@Repository
public interface StockLogRepository extends JpaRepository<StockLog, Long> {

    List<StockLog> findAllByOrderByTanggalDesc();
}