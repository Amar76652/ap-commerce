package com.apcommerce.order.service;

import com.apcommerce.order.client.ProductClient;
import com.apcommerce.order.model.Order;
import com.apcommerce.order.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {

    private final Map<Long, Order> orders = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Autowired
    private ProductClient productClient;

    public OrderService() {
        // Initialize with sample data
        List<Order.OrderItem> items = Arrays.asList(
                new Order.OrderItem(1L, "Laptop", 1, 999.99)
        );
        orders.put(1L, new Order(1L, "John Doe", items, 999.99, "COMPLETED"));
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(orders.values());
    }

    public Order getOrderById(Long id) {
        return orders.get(id);
    }

    public Order createOrder(Order order) {
        Long id = idGenerator.getAndIncrement();
        order.setId(id);

        // Calculate total amount using Product Service
        double totalAmount = 0.0;
        for (Order.OrderItem item : order.getItems()) {
            try {
                Product product = productClient.getProductById(item.getProductId());
                if (product != null) {
                    item.setProductName(product.getName());
                    item.setPrice(product.getPrice());
                    totalAmount += product.getPrice() * item.getQuantity();
                }
            } catch (Exception e) {
                // Handle Feign client error
                totalAmount += item.getPrice() * item.getQuantity();
            }
        }

        order.setTotalAmount(totalAmount);
        order.setStatus("PENDING");
        orders.put(id, order);
        return order;
    }
}
