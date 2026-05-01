package com.computershop.dto.request;

import com.computershop.enums.LaptopSize;
import com.computershop.enums.ProductType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class LaptopRequest extends ProductCreateRequest {

    @NotNull(message = "Laptop size is required")
    private LaptopSize size;

    public LaptopRequest(String serialNumber, String manufacturer,
                         java.math.BigDecimal price, Integer quantity,
                         LaptopSize size) {
        super(serialNumber, manufacturer, price, quantity, ProductType.LAPTOP);
        this.size = size;
    }
}