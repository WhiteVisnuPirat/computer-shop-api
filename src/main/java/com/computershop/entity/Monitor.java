package com.computershop.entity;

import com.computershop.enums.ProductType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "monitors")
@PrimaryKeyJoinColumn(name = "product_id")
@DiscriminatorValue("MONITOR")
public class Monitor extends Product {

    @Column(nullable = false)
    private Integer diagonal;

    @Builder
    public Monitor(String serialNumber, String manufacturer,
                   BigDecimal price, Integer quantity,
                   Integer diagonal) {
        super(serialNumber, manufacturer, price, quantity, ProductType.MONITOR);
        this.diagonal = diagonal;
    }
}