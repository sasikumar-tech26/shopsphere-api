package com.shopsphere.service;

import com.shopsphere.dto.OrderLineRequest;
import com.shopsphere.dto.OrderRequest;
import com.shopsphere.exception.OrderRejectedException;
import com.shopsphere.exception.ResourceNotFoundException;
import com.shopsphere.model.Order;
import com.shopsphere.model.OrderItem;
import com.shopsphere.model.OrderStatus;
import com.shopsphere.model.Product;
import com.shopsphere.repository.OrderRepository;
import com.shopsphere.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    /**
     * Same idea as Week 2: check EVERY item first, and only then reduce stock.
     * @Transactional means that if anything throws, all database changes are rolled back.
     */
    @Transactional
    public Order placeOrder(OrderRequest request) {
        // Step 1: total up the quantity needed per product
        // (the same product may appear on more than one line).
        Map<Long, Integer> needed = new LinkedHashMap<>();
        for (OrderLineRequest line : request.items()) {
            needed.merge(line.productId(), line.quantity(), Integer::sum);
        }

        // Step 2: check everything. Nothing is changed in this loop.
        Map<Long, Product> products = new LinkedHashMap<>();
        for (Map.Entry<Long, Integer> entry : needed.entrySet()) {
            Long productId = entry.getKey();
            int quantity = entry.getValue();

            Product product = productRepository.findById(productId)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Product " + productId + " not found."));

            if (product.getStockQuantity() < quantity) {
                throw new OrderRejectedException("Not enough stock for '" + product.getName()
                        + "' (ID " + productId + "). Requested " + quantity
                        + ", available " + product.getStockQuantity() + ".");
            }
            products.put(productId, product);
        }

        // Step 3: every check passed, so it is now safe to reduce stock and build the order.
        Order order = new Order();
        for (Map.Entry<Long, Integer> entry : needed.entrySet()) {
            Product product = products.get(entry.getKey());
            product.decreaseStock(entry.getValue());
            order.addItem(new OrderItem(product.getId(), entry.getValue(), product.getPrice()));
        }
        order.setStatus(OrderStatus.COMPLETED);

        productRepository.saveAll(products.values());
        return orderRepository.save(order);
    }

    public Order getById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order " + id + " not found."));
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }
}
