package com.computershop.entity;

import com.computershop.enums.FormFactor;
import com.computershop.enums.ProductType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "desktop_computers")
@PrimaryKeyJoinColumn(name = "product_id")
@DiscriminatorValue("DESKTOP")
public class DesktopComputer extends Product {

    @Enumerated(EnumType.STRING)
    @Column(name = "form_factor", nullable = false)
    private FormFactor formFactor;

    @Builder
    public DesktopComputer(String serialNumber, String manufacturer,
                           BigDecimal price, Integer quantity,
                           FormFactor formFactor) {
        super(serialNumber, manufacturer, price, quantity, ProductType.DESKTOP);
        this.formFactor = formFactor;
    }
}