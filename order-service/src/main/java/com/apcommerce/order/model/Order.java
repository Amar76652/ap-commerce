package com.apcommerce.order.model;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    private Long id;
    private String customerName;
    private List<OrderItem> items;
    private Double totalAmount;
    private LocalDateTime orderDate;
    private String status;

    // Custom constructor without orderDate (sets it automatically)
    public Order(Long id, String customerName, List<OrderItem> items, Double totalAmount, String status) {
        this.id = id;
        this.customerName = customerName;
        this.items = items;
        this.totalAmount = totalAmount;
        this.orderDate = LocalDateTime.now();
        this.status = status;
    }


    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OrderItem {
        private Long productId;
        private String productName;
        private Integer quantity;
        private Double price;
    }
}
