package com.computershop.dto.response;

import com.computershop.enums.ProductType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {
    private Long id;
    private String serialNumber;
    private String manufacturer;
    private BigDecimal price;
    private Integer quantity;
    private ProductType productType;
    private Instant createdAt;
    private Instant updatedAt;
    private String createdBy;
    private String updatedBy;
    private Long version;
    private Boolean isActive;

    private String formFactor;
    private String laptopSize;
    private Integer diagonal;
    private Integer capacity;
}