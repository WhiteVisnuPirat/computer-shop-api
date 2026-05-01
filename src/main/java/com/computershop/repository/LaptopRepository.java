package com.computershop.repository;

import com.computershop.entity.Laptop;
import com.computershop.enums.LaptopSize;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LaptopRepository extends JpaRepository<Laptop, Long> {

    List<Laptop> findBySize(LaptopSize size);

    Page<Laptop> findByManufacturer(String manufacturer, Pageable pageable);

    boolean existsBySerialNumber(String serialNumber);
}