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
public class HardDriveRequest extends ProductCreateRequest {

    @NotNull(message = "Capacity is required")
    @Min(value = 120, message = "Capacity must be at least 120 GB")
    @Max(value = 20000, message = "Capacity cannot exceed 20 TB")
    private Integer capacity;

    public HardDriveRequest(String serialNumber, String manufacturer,
                            java.math.BigDecimal price, Integer quantity,
                            Integer capacity) {
        super(serialNumber, manufacturer, price, quantity, ProductType.HARD_DRIVE);
        this.capacity = capacity;
    }
}