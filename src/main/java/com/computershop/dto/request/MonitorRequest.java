package com.computershop.dto.request;

import com.computershop.enums.ProductType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class MonitorRequest extends ProductCreateRequest {

    @NotNull(message = "Diagonal is required")
    @Min(value = 13, message = "Diagonal must be at least 13 inches")
    @Max(value = 49, message = "Diagonal cannot exceed 49 inches")
    private Integer diagonal;

    public MonitorRequest(String serialNumber, String manufacturer,
                          java.math.BigDecimal price, Integer quantity,
                          Integer diagonal) {
        super(serialNumber, manufacturer, price, quantity, ProductType.MONITOR);
        this.diagonal = diagonal;
    }
}