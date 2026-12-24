package com.shopsphere.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private int stockQuantity;

    // JPA needs a no-argument constructor.
    protected Product() {
    }

    public Product(String name, BigDecimal price, int stockQuantity) {
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    // Same stock rules as Weeks 1-2: stock can never go negative.
    public boolean increaseStock(int amount) {
        if (amount <= 0) {
            return false;
        }
        stockQuantity += amount;
        return true;
    }

    public boolean decreaseStock(int amount) {
        if (amount <= 0 || amount > stockQuantity) {
            return false;
        }
        stockQuantity -= amount;
        return true;
    }
}
