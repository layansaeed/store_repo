package com.example.store.service;

import com.example.store.model.Order;
import com.example.store.model.Product;
import com.example.store.repository.OrderRepository;
import com.example.store.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Transactional
    public Product createProductWithOrders(Product product, Set<Long> orderIds) {

        if (orderIds == null || orderIds.isEmpty()) {
            product.setOrders(new HashSet<>());
            return productRepository.save(product);
        }

        Set<Order> orders = new HashSet<>(orderRepository.findAllById(orderIds));

        if (orders.size() != orderIds.size()) {
            throw new RuntimeException("Some order IDs do not exist. Requested=" + orderIds
                    + " Found=" + orders.stream().map(Order::getId).toList());
        }

        // Owning side is Product.orders
        product.setOrders(orders);

        // Save product -> Hibernate inserts rows into product_order
        Product saved = productRepository.save(product);

        return saved;
    }

    public Product getProduct(Long productId) {
        return productRepository.findById(productId).orElse(null);
    }
}
