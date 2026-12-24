package com.shopsphere.service;

import com.shopsphere.dto.ProductRequest;
import com.shopsphere.exception.ResourceNotFoundException;
import com.shopsphere.model.Product;
import com.shopsphere.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.RoundingMode;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product create(ProductRequest request) {
        Product product = new Product(
                request.name().trim(),
                request.price().setScale(2, RoundingMode.HALF_UP),
                request.stockQuantity());
        return productRepository.save(product);
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product getById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product " + id + " not found."));
    }
}
