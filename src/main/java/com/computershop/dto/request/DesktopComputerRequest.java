package com.computershop.dto.request;

import com.computershop.enums.FormFactor;
import com.computershop.enums.ProductType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class DesktopComputerRequest extends ProductCreateRequest {

    @NotNull(message = "Form factor is required")
    private FormFactor formFactor;

    public DesktopComputerRequest(String serialNumber, String manufacturer,
                                  java.math.BigDecimal price, Integer quantity,
                                  FormFactor formFactor) {
        super(serialNumber, manufacturer, price, quantity, ProductType.DESKTOP);
        this.formFactor = formFactor;
    }
}