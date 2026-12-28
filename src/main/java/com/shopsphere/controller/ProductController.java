
package com.shopsphere.controller;

import com.shopsphere.dto.ProductRequest;
import com.shopsphere.model.Product;
import com.shopsphere.service.ProductService;
import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Create a new product
    @PostMapping
    public ResponseEntity<Product> create(
            @Valid @RequestBody ProductRequest request) {

        Product created = productService.create(request);

        return ResponseEntity
                .created(URI.create("/products/" + created.getId()))
                .body(created);
    }

    // Get all products
    @GetMapping
    public ResponseEntity<List<Product>> list() {

        return ResponseEntity.ok(productService.findAll());
    }

    // Get product by ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> get(@PathVariable Long id) {

        return ResponseEntity.ok(productService.getById(id));
    }

    // Get product stock by ID
    @GetMapping("/{id}/stock")
    public ResponseEntity<Integer> getStock(@PathVariable Long id) {

        Product product = productService.getById(id);

        return ResponseEntity.ok(product.getStockQuantity());
    }
}
