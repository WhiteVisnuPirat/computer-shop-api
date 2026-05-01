package com.computershop.repository;

import com.computershop.entity.HardDrive;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HardDriveRepository extends JpaRepository<HardDrive, Long> {

    List<HardDrive> findByCapacityGreaterThanEqual(Integer capacity);

    Page<HardDrive> findByCapacityBetween(Integer minCapacity, Integer maxCapacity, Pageable pageable);

    boolean existsBySerialNumber(String serialNumber);
}