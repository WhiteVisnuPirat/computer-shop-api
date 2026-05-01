package com.computershop.controller;

import com.computershop.dto.request.*;
import com.computershop.dto.response.PageResponse;
import com.computershop.dto.response.ProductResponse;
import com.computershop.enums.ProductType;
import com.computershop.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@Tag(name = "Product Management", description = "Endpoints for managing computer shop products")
public class ProductController {

    private final ProductService productService;

    @PostMapping("/desktops")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    @Operation(summary = "Create a new desktop computer")
    public ResponseEntity<ProductResponse> createDesktop(@Valid @RequestBody DesktopComputerRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.createDesktop(request));
    }

    @PostMapping("/laptops")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<ProductResponse> createLaptop(@Valid @RequestBody LaptopRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.createLaptop(request));
    }

    @PostMapping("/monitors")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<ProductResponse> createMonitor(@Valid @RequestBody MonitorRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.createMonitor(request));
    }

    @PostMapping("/hard-drives")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<ProductResponse> createHardDrive(@Valid @RequestBody HardDriveRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.createHardDrive(request));
    }

    @PutMapping("/desktops/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<ProductResponse> updateDesktop(@PathVariable Long id, @Valid @RequestBody DesktopComputerRequest request) {
        return ResponseEntity.ok(productService.updateDesktop(id, request));
    }

    @PutMapping("/laptops/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<ProductResponse> updateLaptop(@PathVariable Long id, @Valid @RequestBody LaptopRequest request) {
        return ResponseEntity.ok(productService.updateLaptop(id, request));
    }

    @PutMapping("/monitors/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<ProductResponse> updateMonitor(@PathVariable Long id, @Valid @RequestBody MonitorRequest request) {
        return ResponseEntity.ok(productService.updateMonitor(id, request));
    }

    @PutMapping("/hard-drives/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<ProductResponse> updateHardDrive(@PathVariable Long id, @Valid @RequestBody HardDriveRequest request) {
        return ResponseEntity.ok(productService.updateHardDrive(id, request));
    }

    @GetMapping("/type/{type}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<PageResponse<ProductResponse>> getProductsByType(
            @PathVariable ProductType type,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(productService.getProductsByType(type, page, size));
    }

    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    @GetMapping("/search")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<PageResponse<ProductResponse>> searchProducts(
            @RequestParam(required = false) String manufacturer,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(productService.getProductsWithFilters(manufacturer, minPrice, maxPrice, page, size));
    }
}