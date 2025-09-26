package com.microshop.order_service.service;

import com.microshop.order_service.client.ProductClient;
import com.microshop.order_service.client.UserClient;
import com.microshop.order_service.dto.UserDto;
import com.microshop.order_service.dto.ProductDto;
import com.microshop.order_service.entity.Order;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {

    private final UserClient userClient;
    private final ProductClient productClient;

    private final Map<Long, Order> orders = new HashMap<>();
    private final AtomicLong counter = new AtomicLong(1);

    public OrderService(UserClient userClient, ProductClient productClient) {
        this.userClient = userClient;
        this.productClient = productClient;
    }

    public Order createOrder(Long userId, Long productId, int quantity) {
        UserDto user = userClient.getUserById(userId);
        if (user == null) throw new RuntimeException("User not found");

        ProductDto product = productClient.getProductById(productId);
        if (product == null) throw new RuntimeException("Product not found");

        double totalPrice = product.getPrice() * quantity;

        Order order = new Order(counter.getAndIncrement(), userId, productId, quantity, totalPrice);
        orders.put(order.getId(), order);

        return order;
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(orders.values());
    }
}
