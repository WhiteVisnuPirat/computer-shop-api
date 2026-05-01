package com.computershop.repository;

import com.computershop.entity.DesktopComputer;
import com.computershop.enums.FormFactor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DesktopComputerRepository extends JpaRepository<DesktopComputer, Long> {

    List<DesktopComputer> findByFormFactor(FormFactor formFactor);

    Page<DesktopComputer> findByManufacturer(String manufacturer, Pageable pageable);

    boolean existsBySerialNumber(String serialNumber);
}