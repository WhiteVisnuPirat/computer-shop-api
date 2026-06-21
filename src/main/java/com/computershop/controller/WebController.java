package com.computershop.controller;

import com.computershop.dto.response.PageResponse;
import com.computershop.dto.response.ProductResponse;
import com.computershop.enums.ProductType;
import com.computershop.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class WebController {

    private final ProductService productService;

    @GetMapping("/")
    public String index() {
        return "redirect:/products";
    }

    // ИЗМЕНИЛ: теперь /login, а не /web/login
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // ИЗМЕНИЛ: теперь /products, а не /web/products
    @GetMapping("/products")
    public String listProducts(Model model) {
        try {
            PageResponse<ProductResponse> pageResponse = productService.getProductsWithFilters(
                    null, null, null, 0, 100);

            model.addAttribute("products", pageResponse.getContent());
            model.addAttribute("totalElements", pageResponse.getTotalElements());
            model.addAttribute("productTypes", ProductType.values());
            model.addAttribute("currentPage", 0);
            model.addAttribute("totalPages", 1);
        } catch (Exception e) {
            model.addAttribute("products", java.util.List.of());
            model.addAttribute("totalElements", 0);
            model.addAttribute("productTypes", ProductType.values());
            model.addAttribute("currentPage", 0);
            model.addAttribute("totalPages", 1);
        }

        return "products";
    }
}