package com.computershop.repository;

import com.computershop.entity.Product;
import com.computershop.enums.ProductType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySerialNumber(String serialNumber);

    Page<Product> findByProductType(ProductType productType, Pageable pageable);

    Page<Product> findByManufacturer(String manufacturer, Pageable pageable);

    @Query("SELECT p FROM Product p WHERE " +
            "(:manufacturer IS NULL OR p.manufacturer = :manufacturer) AND " +
            "(:minPrice IS NULL OR p.price >= :minPrice) AND " +
            "(:maxPrice IS NULL OR p.price <= :maxPrice)")
    Page<Product> findByFilters(@Param("manufacturer") String manufacturer,
                                @Param("minPrice") BigDecimal minPrice,
                                @Param("maxPrice") BigDecimal maxPrice,
                                Pageable pageable);

    boolean existsBySerialNumber(String serialNumber);

    long countByProductType(ProductType productType);

    @Query("SELECT AVG(p.price) FROM Product p WHERE p.productType = :productType")
    BigDecimal getAveragePriceByType(@Param("productType") ProductType productType);
}