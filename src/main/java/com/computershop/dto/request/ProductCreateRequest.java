package com.computershop.dto.request;

import com.computershop.enums.ProductType;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "productType", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = DesktopComputerRequest.class, name = "DESKTOP"),
        @JsonSubTypes.Type(value = LaptopRequest.class, name = "LAPTOP"),
        @JsonSubTypes.Type(value = MonitorRequest.class, name = "MONITOR"),
        @JsonSubTypes.Type(value = HardDriveRequest.class, name = "HARD_DRIVE")
})
public abstract class ProductCreateRequest {

    @NotBlank(message = "Serial number is required")
    @Pattern(regexp = "^[A-Z0-9]{8,20}$", message = "Serial number must be 8-20 alphanumeric characters")
    protected String serialNumber;

    @NotBlank(message = "Manufacturer is required")
    @Size(min = 2, max = 100, message = "Manufacturer must be between 2 and 100 characters")
    protected String manufacturer;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    @DecimalMax(value = "999999.99", message = "Price must be less than 1,000,000")
    protected BigDecimal price;

    @NotNull(message = "Quantity is required")
    @Min(value = 0, message = "Quantity cannot be negative")
    @Max(value = 10000, message = "Quantity cannot exceed 10000")
    protected Integer quantity;

    @NotNull(message = "Product type is required")
    protected ProductType productType;
}