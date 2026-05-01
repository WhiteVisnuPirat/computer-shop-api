package com.computershop.integration;

import com.computershop.dto.request.DesktopComputerRequest;
import com.computershop.dto.request.LaptopRequest;
import com.computershop.enums.FormFactor;
import com.computershop.enums.LaptopSize;
import com.computershop.enums.ProductType;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class ProductControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createDesktopComputer_Success() throws Exception {
        DesktopComputerRequest request = new DesktopComputerRequest();
        request.setSerialNumber("DESK123456");
        request.setManufacturer("Dell");
        request.setPrice(new BigDecimal("899.99"));
        request.setQuantity(10);
        request.setProductType(ProductType.DESKTOP);
        request.setFormFactor(FormFactor.DESKTOP);

        mockMvc.perform(post("/api/v1/products/desktops")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.serialNumber").value("DESK123456"))
                .andExpect(jsonPath("$.manufacturer").value("Dell"))
                .andExpect(jsonPath("$.price").value(899.99))
                .andExpect(jsonPath("$.productType").value("DESKTOP"));
    }

    @Test
    void createLaptop_Success() throws Exception {
        LaptopRequest request = new LaptopRequest();
        request.setSerialNumber("LAP123456");
        request.setManufacturer("Apple");
        request.setPrice(new BigDecimal("1299.99"));
        request.setQuantity(5);
        request.setProductType(ProductType.LAPTOP);
        request.setSize(LaptopSize.SIZE_15);

        mockMvc.perform(post("/api/v1/products/laptops")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.serialNumber").value("LAP123456"))
                .andExpect(jsonPath("$.manufacturer").value("Apple"))
                .andExpect(jsonPath("$.price").value(1299.99));
    }

    @Test
    void createDesktopComputer_DuplicateSerialNumber_ReturnsConflict() throws Exception {
        DesktopComputerRequest request = new DesktopComputerRequest();
        request.setSerialNumber("DUPLICATE123");
        request.setManufacturer("HP");
        request.setPrice(new BigDecimal("699.99"));
        request.setQuantity(5);
        request.setProductType(ProductType.DESKTOP);
        request.setFormFactor(FormFactor.NETTOP);

        mockMvc.perform(post("/api/v1/products/desktops")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/api/v1/products/desktops")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isConflict());
    }

    @Test
    void getProductById_Success() throws Exception {
        DesktopComputerRequest request = new DesktopComputerRequest();
        request.setSerialNumber("GETTEST123");
        request.setManufacturer("Apple");
        request.setPrice(new BigDecimal("1299.99"));
        request.setQuantity(3);
        request.setProductType(ProductType.DESKTOP);
        request.setFormFactor(FormFactor.ALL_IN_ONE);

        String response = mockMvc.perform(post("/api/v1/products/desktops")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long id = objectMapper.readTree(response).get("id").asLong();

        mockMvc.perform(get("/api/v1/products/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.serialNumber").value("GETTEST123"));
    }

    @Test
    void getProductById_NotFound_Returns404() throws Exception {
        mockMvc.perform(get("/api/v1/products/{id}", 99999L))
                .andExpect(status().isNotFound());
    }

    @Test
    void getProductsByType_Success() throws Exception {
        mockMvc.perform(get("/api/v1/products/type/DESKTOP")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.pageNumber").value(0))
                .andExpect(jsonPath("$.pageSize").value(10));
    }

    @Test
    void searchProducts_WithFilters_Success() throws Exception {
        mockMvc.perform(get("/api/v1/products/search")
                        .param("manufacturer", "Dell")
                        .param("minPrice", "500")
                        .param("maxPrice", "1500")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    void createDesktopComputer_InvalidSerialNumber_ReturnsBadRequest() throws Exception {
        DesktopComputerRequest request = new DesktopComputerRequest();
        request.setSerialNumber("INVALID");
        request.setManufacturer("Dell");
        request.setPrice(new BigDecimal("899.99"));
        request.setQuantity(10);
        request.setProductType(ProductType.DESKTOP);
        request.setFormFactor(FormFactor.DESKTOP);

        mockMvc.perform(post("/api/v1/products/desktops")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }
}