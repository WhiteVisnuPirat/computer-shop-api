package com.computershop.service;

import com.computershop.dto.request.*;
import com.computershop.dto.response.PageResponse;
import com.computershop.dto.response.ProductResponse;
import com.computershop.entity.*;
import com.computershop.enums.ProductType;
import com.computershop.exception.DuplicateResourceException;
import com.computershop.exception.ResourceNotFoundException;
import com.computershop.mapper.ProductMapper;
import com.computershop.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository productRepository;
    private final DesktopComputerRepository desktopRepository;
    private final LaptopRepository laptopRepository;
    private final MonitorRepository monitorRepository;
    private final HardDriveRepository hardDriveRepository;
    private final ProductMapper productMapper;

    @Transactional
    @CacheEvict(value = {"products", "product"}, allEntries = true)
    @Retryable(value = {Exception.class}, maxAttempts = 3, backoff = @Backoff(delay = 1000))
    public ProductResponse createDesktop(DesktopComputerRequest request) {
        log.info("Creating desktop computer with serial number: {}", request.getSerialNumber());

        validateSerialNumber(request.getSerialNumber());

        DesktopComputer entity = productMapper.toEntity(request);
        DesktopComputer saved = desktopRepository.save(entity);

        log.info("Desktop computer created successfully with ID: {}", saved.getId());
        return productMapper.toResponse(saved);
    }

    @Transactional
    @CacheEvict(value = {"products", "product"}, allEntries = true)
    public ProductResponse createLaptop(LaptopRequest request) {
        log.info("Creating laptop with serial number: {}", request.getSerialNumber());

        validateSerialNumber(request.getSerialNumber());

        Laptop entity = productMapper.toEntity(request);
        Laptop saved = laptopRepository.save(entity);

        log.info("Laptop created successfully with ID: {}", saved.getId());
        return productMapper.toResponse(saved);
    }

    @Transactional
    @CacheEvict(value = {"products", "product"}, allEntries = true)
    public ProductResponse createMonitor(MonitorRequest request) {
        log.info("Creating monitor with serial number: {}", request.getSerialNumber());

        validateSerialNumber(request.getSerialNumber());

        Monitor entity = productMapper.toEntity(request);
        Monitor saved = monitorRepository.save(entity);

        log.info("Monitor created successfully with ID: {}", saved.getId());
        return productMapper.toResponse(saved);
    }

    @Transactional
    @CacheEvict(value = {"products", "product"}, allEntries = true)
    public ProductResponse createHardDrive(HardDriveRequest request) {
        log.info("Creating hard drive with serial number: {}", request.getSerialNumber());

        validateSerialNumber(request.getSerialNumber());

        HardDrive entity = productMapper.toEntity(request);
        HardDrive saved = hardDriveRepository.save(entity);

        log.info("Hard drive created successfully with ID: {}", saved.getId());
        return productMapper.toResponse(saved);
    }

    @Transactional
    @CacheEvict(value = {"products", "product"}, allEntries = true)
    public ProductResponse updateDesktop(Long id, DesktopComputerRequest request) {
        log.info("Updating desktop computer with ID: {}", id);

        DesktopComputer desktop = desktopRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Desktop computer", "id", id));

        if (!desktop.getSerialNumber().equals(request.getSerialNumber())) {
            validateSerialNumber(request.getSerialNumber());
        }

        productMapper.updateEntity(desktop, request);
        DesktopComputer updated = desktopRepository.save(desktop);

        log.info("Desktop computer updated successfully with ID: {}", updated.getId());
        return productMapper.toResponse(updated);
    }

    @Transactional
    @CacheEvict(value = {"products", "product"}, allEntries = true)
    public ProductResponse updateLaptop(Long id, LaptopRequest request) {
        log.info("Updating laptop with ID: {}", id);

        Laptop laptop = laptopRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Laptop", "id", id));

        if (!laptop.getSerialNumber().equals(request.getSerialNumber())) {
            validateSerialNumber(request.getSerialNumber());
        }

        productMapper.updateEntity(laptop, request);
        Laptop updated = laptopRepository.save(laptop);

        log.info("Laptop updated successfully with ID: {}", updated.getId());
        return productMapper.toResponse(updated);
    }

    @Transactional
    @CacheEvict(value = {"products", "product"}, allEntries = true)
    public ProductResponse updateMonitor(Long id, MonitorRequest request) {
        log.info("Updating monitor with ID: {}", id);

        Monitor monitor = monitorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Monitor", "id", id));

        if (!monitor.getSerialNumber().equals(request.getSerialNumber())) {
            validateSerialNumber(request.getSerialNumber());
        }

        productMapper.updateEntity(monitor, request);
        Monitor updated = monitorRepository.save(monitor);

        log.info("Monitor updated successfully with ID: {}", updated.getId());
        return productMapper.toResponse(updated);
    }

    @Transactional
    @CacheEvict(value = {"products", "product"}, allEntries = true)
    public ProductResponse updateHardDrive(Long id, HardDriveRequest request) {
        log.info("Updating hard drive with ID: {}", id);

        HardDrive hardDrive = hardDriveRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hard drive", "id", id));

        if (!hardDrive.getSerialNumber().equals(request.getSerialNumber())) {
            validateSerialNumber(request.getSerialNumber());
        }

        productMapper.updateEntity(hardDrive, request);
        HardDrive updated = hardDriveRepository.save(hardDrive);

        log.info("Hard drive updated successfully with ID: {}", updated.getId());
        return productMapper.toResponse(updated);
    }

    @Cacheable(value = "products", key = "#type.name() + '_' + #page + '_' + #size")
    public PageResponse<ProductResponse> getProductsByType(ProductType type, int page, int size) {
        log.debug("Fetching products by type: {}, page: {}, size: {}", type, page, size);

        validatePageParams(page, size);

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Product> productPage = productRepository.findByProductType(type, pageable);

        return buildPageResponse(productPage);
    }

    @Cacheable(value = "product", key = "#id")
    public ProductResponse getProductById(Long id) {
        log.debug("Fetching product by ID: {}", id);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));

        return productMapper.toResponse(product);
    }

    public PageResponse<ProductResponse> getProductsWithFilters(String manufacturer,
                                                                BigDecimal minPrice,
                                                                BigDecimal maxPrice,
                                                                int page,
                                                                int size) {
        log.debug("Fetching products with filters - manufacturer: {}, minPrice: {}, maxPrice: {}",
                manufacturer, minPrice, maxPrice);

        validatePageParams(page, size);

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Product> productPage = productRepository.findByFilters(manufacturer, minPrice, maxPrice, pageable);

        return buildPageResponse(productPage);
    }

    private void validateSerialNumber(String serialNumber) {
        if (productRepository.existsBySerialNumber(serialNumber)) {
            throw new DuplicateResourceException("Product", "serialNumber", serialNumber);
        }
    }

    private void validatePageParams(int page, int size) {
        if (page < 0) {
            throw new IllegalArgumentException("Page index must not be less than zero");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("Page size must be between 1 and 100");
        }
    }

    private PageResponse<ProductResponse> buildPageResponse(Page<Product> page) {
        return PageResponse.<ProductResponse>builder()
                .content(page.getContent().stream()
                        .map(productMapper::toResponse)
                        .toList())
                .pageNumber(page.getNumber())
                .pageSize(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .first(page.isFirst())
                .last(page.isLast())
                .empty(page.isEmpty())
                .build();
    }
}