package com.re.bt4.controller;

import com.re.bt4.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    private final Map<String, Product> products = new LinkedHashMap<>();

    public ProductController() {
        products.put("P001", new Product("P001", "Laptop", 1500.0, 10));
        products.put("P002", new Product("P002", "Mouse", 20.0, 50));
    }

    @GetMapping
    public List<Product> getProducts() {
        return new ArrayList<>(products.values());
    }

    @PostMapping
    public ResponseEntity<?> createProduct(@RequestBody Product product) {
        if (product.getId() == null || product.getId().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Product ID must not be blank"));
        }

        if (products.containsKey(product.getId())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Product with ID " + product.getId() + " already exists"));
        }

        products.put(product.getId(), product);
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(@PathVariable String productId, @RequestBody Product product) {
        if (!products.containsKey(productId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Product with ID " + productId + " does not exist"));
        }

        product.setId(productId);
        products.put(productId, product);
        return ResponseEntity.ok(product);
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Map<String, String>> deleteProduct(@PathVariable String productId) {
        if (!products.containsKey(productId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Product with ID " + productId + " does not exist"));
        }

        products.remove(productId);
        return ResponseEntity.ok(Map.of("message", "Product with ID " + productId + " deleted successfully"));
    }
}
