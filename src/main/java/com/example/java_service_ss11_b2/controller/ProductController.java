package com.example.java_service_ss11_b2.controller;

import com.example.java_service_ss11_b2.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stock")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/update")
    public ResponseEntity<?> updateStock(
            @RequestParam String productId,
            @RequestParam int quantityChange
    ) {
        int result = productService.updateStock(productId, quantityChange);
        return ResponseEntity.ok("New stock: " + result);
    }
}