package com.computershop.repository;

import com.computershop.entity.Monitor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MonitorRepository extends JpaRepository<Monitor, Long> {

    List<Monitor> findByDiagonal(Integer diagonal);

    Page<Monitor> findByDiagonalBetween(Integer minDiagonal, Integer maxDiagonal, Pageable pageable);

    boolean existsBySerialNumber(String serialNumber);
}