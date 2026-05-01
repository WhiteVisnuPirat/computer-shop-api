package com.computershop.mapper;

import com.computershop.dto.request.*;
import com.computershop.dto.response.ProductResponse;
import com.computershop.entity.*;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public DesktopComputer toEntity(DesktopComputerRequest request) {
        if (request == null) {
            return null;
        }

        return DesktopComputer.builder()
                .serialNumber(request.getSerialNumber())
                .manufacturer(request.getManufacturer())
                .price(request.getPrice())
                .quantity(request.getQuantity())
                .formFactor(request.getFormFactor())
                .build();
    }

    public Laptop toEntity(LaptopRequest request) {
        if (request == null) {
            return null;
        }

        return Laptop.builder()
                .serialNumber(request.getSerialNumber())
                .manufacturer(request.getManufacturer())
                .price(request.getPrice())
                .quantity(request.getQuantity())
                .size(request.getSize())
                .build();
    }

    public Monitor toEntity(MonitorRequest request) {
        if (request == null) {
            return null;
        }

        return Monitor.builder()
                .serialNumber(request.getSerialNumber())
                .manufacturer(request.getManufacturer())
                .price(request.getPrice())
                .quantity(request.getQuantity())
                .diagonal(request.getDiagonal())
                .build();
    }

    public HardDrive toEntity(HardDriveRequest request) {
        if (request == null) {
            return null;
        }

        return HardDrive.builder()
                .serialNumber(request.getSerialNumber())
                .manufacturer(request.getManufacturer())
                .price(request.getPrice())
                .quantity(request.getQuantity())
                .capacity(request.getCapacity())
                .build();
    }

    public ProductResponse toResponse(Product product) {
        if (product == null) {
            return null;
        }

        ProductResponse.ProductResponseBuilder builder = ProductResponse.builder()
                .id(product.getId())
                .serialNumber(product.getSerialNumber())
                .manufacturer(product.getManufacturer())
                .price(product.getPrice())
                .quantity(product.getQuantity())
                .productType(product.getProductType())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .createdBy(product.getCreatedBy())
                .updatedBy(product.getUpdatedBy())
                .version(product.getVersion())
                .isActive(product.getIsActive());

        if (product instanceof DesktopComputer) {
            DesktopComputer desktop = (DesktopComputer) product;
            builder.formFactor(desktop.getFormFactor() != null ? desktop.getFormFactor().name() : null);
        } else if (product instanceof Laptop) {
            Laptop laptop = (Laptop) product;
            builder.laptopSize(laptop.getSize() != null ? laptop.getSize().name() : null);
        } else if (product instanceof Monitor) {
            Monitor monitor = (Monitor) product;
            builder.diagonal(monitor.getDiagonal());
        } else if (product instanceof HardDrive) {
            HardDrive hardDrive = (HardDrive) product;
            builder.capacity(hardDrive.getCapacity());
        }

        return builder.build();
    }

    public void updateEntity(DesktopComputer entity, DesktopComputerRequest request) {
        if (request == null) {
            return;
        }

        if (request.getSerialNumber() != null) {
            entity.setSerialNumber(request.getSerialNumber());
        }
        if (request.getManufacturer() != null) {
            entity.setManufacturer(request.getManufacturer());
        }
        if (request.getPrice() != null) {
            entity.setPrice(request.getPrice());
        }
        if (request.getQuantity() != null) {
            entity.setQuantity(request.getQuantity());
        }
        if (request.getFormFactor() != null) {
            entity.setFormFactor(request.getFormFactor());
        }
    }

    public void updateEntity(Laptop entity, LaptopRequest request) {
        if (request == null) {
            return;
        }

        if (request.getSerialNumber() != null) {
            entity.setSerialNumber(request.getSerialNumber());
        }
        if (request.getManufacturer() != null) {
            entity.setManufacturer(request.getManufacturer());
        }
        if (request.getPrice() != null) {
            entity.setPrice(request.getPrice());
        }
        if (request.getQuantity() != null) {
            entity.setQuantity(request.getQuantity());
        }
        if (request.getSize() != null) {
            entity.setSize(request.getSize());
        }
    }

    public void updateEntity(Monitor entity, MonitorRequest request) {
        if (request == null) {
            return;
        }

        if (request.getSerialNumber() != null) {
            entity.setSerialNumber(request.getSerialNumber());
        }
        if (request.getManufacturer() != null) {
            entity.setManufacturer(request.getManufacturer());
        }
        if (request.getPrice() != null) {
            entity.setPrice(request.getPrice());
        }
        if (request.getQuantity() != null) {
            entity.setQuantity(request.getQuantity());
        }
        if (request.getDiagonal() != null) {
            entity.setDiagonal(request.getDiagonal());
        }
    }

    public void updateEntity(HardDrive entity, HardDriveRequest request) {
        if (request == null) {
            return;
        }

        if (request.getSerialNumber() != null) {
            entity.setSerialNumber(request.getSerialNumber());
        }
        if (request.getManufacturer() != null) {
            entity.setManufacturer(request.getManufacturer());
        }
        if (request.getPrice() != null) {
            entity.setPrice(request.getPrice());
        }
        if (request.getQuantity() != null) {
            entity.setQuantity(request.getQuantity());
        }
        if (request.getCapacity() != null) {
            entity.setCapacity(request.getCapacity());
        }
    }
}