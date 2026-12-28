
package com.shopsphere.service;

import com.shopsphere.dto.OrderLineRequest;
import com.shopsphere.dto.OrderRequest;
import com.shopsphere.exception.OrderRejectedException;
import com.shopsphere.exception.ResourceNotFoundException;
import com.shopsphere.model.Order;
import com.shopsphere.model.OrderStatus;
import com.shopsphere.model.Product;
import com.shopsphere.repository.OrderRepository;
import com.shopsphere.repository.ProductRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private OrderService orderService;

    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product(
                "Laptop",
                new BigDecimal("45000.00"),
                10
        );

        ReflectionTestUtils.setField(product, "id", 1L);
    }

    private OrderRequest createRequest(Long productId, int quantity) {
        return new OrderRequest(
                List.of(new OrderLineRequest(productId, quantity))
        );
    }

    // Test 1: Successful Order
    @Test
    void placeOrder_whenStockAvailable_shouldCreateOrder() {

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        when(orderRepository.save(any(Order.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Order result = orderService.placeOrder(createRequest(1L, 2));

        assertNotNull(result);
        assertEquals(OrderStatus.COMPLETED, result.getStatus());
        assertEquals(1, result.getItems().size());

        verify(orderRepository).save(any(Order.class));
    }

    // Test 2: Insufficient Stock
    @Test
    void placeOrder_whenStockInsufficient_shouldRejectOrder() {

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        assertThrows(
                OrderRejectedException.class,
                () -> orderService.placeOrder(createRequest(1L, 15))
        );

        assertEquals(10, product.getStockQuantity());

        verify(orderRepository, never()).save(any(Order.class));
    }

    // Test 3: Missing Product
    @Test
    void placeOrder_whenProductMissing_shouldThrowException() {

        when(productRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> orderService.placeOrder(createRequest(999L, 2))
        );

        verify(orderRepository, never()).save(any(Order.class));
    }

    // Test 4: Stock Reduction
    @Test
    void placeOrder_whenSuccessful_shouldReduceStock() {

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        when(orderRepository.save(any(Order.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        orderService.placeOrder(createRequest(1L, 3));

        assertEquals(7, product.getStockQuantity());

        verify(productRepository).saveAll(any());
    }
}
