package com.Handpone.Inventaris.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.Handpone.Inventaris.entity.Smartphone;

@Repository
public interface SmartphoneRepository extends JpaRepository<Smartphone, Long> {

    @Query("""
            SELECT s FROM Smartphone s
            WHERE LOWER(s.merek) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(s.type) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR CAST(s.storage AS string) LIKE CONCAT('%', :keyword, '%')
               OR CAST(s.ram AS string) LIKE CONCAT('%', :keyword, '%')
               OR CAST(s.gaming AS string) LIKE CONCAT('%', :keyword, '%')
               OR CAST(s.refreshRate AS string) LIKE CONCAT('%', :keyword, '%')
               OR CAST(s.harga AS string) LIKE CONCAT('%', :keyword, '%')
               OR CAST(s.stok AS string) LIKE CONCAT('%', :keyword, '%')
               OR (
                    LOWER(:keyword) = 'yes'
                    AND s.gaming = 1
                  )
               OR (
                    LOWER(:keyword) = 'no'
                    AND s.gaming = 0
                  )
            """)
    Page<Smartphone> searchSmartphones(@Param("keyword") String keyword, Pageable pageable);
}