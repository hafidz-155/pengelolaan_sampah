package com.sampah.pengelolaan_sampah.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sampah.pengelolaan_sampah.entity.Sampah;
import com.sampah.pengelolaan_sampah.entity.User;

public interface SampahRepository extends JpaRepository<Sampah, Long> {

    @Query("SELECT SUM(s.berat) FROM Sampah s")
    Double totalBerat();

    @Query("SELECT SUM(s.harga) FROM Sampah s")
    Double totalHarga();

    Page<Sampah> findByNamaContainingIgnoreCase(
            String nama,
            Pageable pageable
    );

    Page<Sampah> findByUser(
            User user,
            Pageable pageable
    );

    Page<Sampah> findByUserAndNamaContainingIgnoreCase(
            User user,
            String nama,
            Pageable pageable
    );
}