package com.apcommerce.product.service;

import com.apcommerce.product.model.Product;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {

    private final Map<Long, Product> products = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public ProductService() {
        // Initialize with sample data
        products.put(1L, new Product(1L, "Laptop", "Gaming Laptop", 999.99, 10));
        products.put(2L, new Product(2L, "Phone", "Smartphone", 699.99, 25));
        products.put(3L, new Product(3L, "Headphones", "Wireless Headphones", 199.99, 50));
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }

    public Product getProductById(Long id) {
        return products.get(id);
    }

    public Product createProduct(Product product) {
        Long id = idGenerator.getAndIncrement();
        product.setId(id);
        products.put(id, product);
        return product;
    }
}
