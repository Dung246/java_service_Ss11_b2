package com.example.java_service_ss11_b2.repository;

import com.example.java_service_ss11_b2.service.Product;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final Map<String, Product> db = new HashMap<>();

    public InMemoryProductRepository() {
        db.put("P1", new Product("P1", 10));
        db.put("P2", new Product("P2", 5));
    }

    @Override
    public Optional<Product> findById(String id) {
        return Optional.ofNullable(db.get(id));
    }

    @Override
    public Product save(Product product) {
        db.put(product.getId(), product);
        return product;
    }
}