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
@Table(name = "hard_drives")
@PrimaryKeyJoinColumn(name = "product_id")
@DiscriminatorValue("HARD_DRIVE")
public class HardDrive extends Product {

    @Column(nullable = false)
    private Integer capacity;

    @Builder
    public HardDrive(String serialNumber, String manufacturer,
                     BigDecimal price, Integer quantity,
                     Integer capacity) {
        super(serialNumber, manufacturer, price, quantity, ProductType.HARD_DRIVE);
        this.capacity = capacity;
    }
}