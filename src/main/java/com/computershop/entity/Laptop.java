package com.computershop.entity;

import com.computershop.enums.LaptopSize;
import com.computershop.enums.ProductType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "laptops")
@PrimaryKeyJoinColumn(name = "product_id")
@DiscriminatorValue("LAPTOP")
public class Laptop extends Product {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LaptopSize size;

    @Builder
    public Laptop(String serialNumber, String manufacturer,
                  BigDecimal price, Integer quantity,
                  LaptopSize size) {
        super(serialNumber, manufacturer, price, quantity, ProductType.LAPTOP);
        this.size = size;
    }
}