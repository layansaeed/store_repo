package com.example.store.controller;


import com.example.store.model.Order;
import com.example.store.model.Product;
import com.example.store.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/create/with/customer")
    public ResponseEntity<String> createCustomerOrder(@RequestBody Order order) {

        String responseMessage = orderService.createCustomerOrder(order);


        if (responseMessage.contains("successfully")) {
            return new ResponseEntity<>(responseMessage, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(responseMessage, HttpStatus.BAD_REQUEST);
        }
    }
    @PostMapping("/create")
    public ResponseEntity<Order> createOrder(@RequestBody Order order) {

        // if products not sent => empty set
        Set<Long> productIds = (order.getProducts() == null)
                ? Collections.emptySet()
                : order.getProducts().stream()
                .filter(p -> p.getId() != null)
                .map(Product::getId)
                .collect(Collectors.toSet());

        Order created = orderService.createOrder(order, productIds);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrder(@PathVariable Long id) {
        Order order = orderService.getOrder(id);
        if (order == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(order);
    }


}
