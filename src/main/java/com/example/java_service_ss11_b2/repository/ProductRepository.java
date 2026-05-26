package com.example.java_service_ss11_b2.repository;

import com.example.java_service_ss11_b2.service.Product;

import java.util.Optional;

public interface ProductRepository {
    Optional<Product> findById(String id);
    Product save(Product product);
}