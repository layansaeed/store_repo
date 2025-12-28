package com.example.store.service;

import com.example.store.model.Customer;
import com.example.store.model.Order;
import com.example.store.model.Product;
import com.example.store.repository.CustomerRepository;
import com.example.store.repository.OrderRepository;
import com.example.store.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ProductRepository productRepository;
    @Transactional
    public Order createOrder(Order order, Set<Long> productIds) {


        // 1) Validate + attach Customer (M:1)
        if (order.getCustomer() == null || order.getCustomer().getId() == null) {
            throw new RuntimeException("Customer ID must be provided!");
        }

        Customer customer = customerRepository.findById(order.getCustomer().getId())
                .orElseThrow(() -> new RuntimeException(
                        "Customer with ID " + order.getCustomer().getId() + " does not exist. Order not created."
                ));

        order.setCustomer(customer);


        // 2) Handle Products (M:M)
        if (productIds == null || productIds.isEmpty()) {
            // no products => save only order with empty set
          // set to empty Because if products stays null, later code or serialization may break.
            order.setProducts(new HashSet<>());
            return orderRepository.save(order);
        }

        //returns the existing Product records from the database. Then we wrap it in a HashSet because:
        //JPA returns a List-like collection, but your relation is a Set.
        // Set avoids duplicates automatically.Example:
        //If user sends [1, 2, 2], the set becomes {1,2}.
        Set<Product> products = new HashSet<>(productRepository.findAllById(productIds));

        // validate all product IDs exist
        if (products.size() != productIds.size()) {
            throw new RuntimeException("Some product IDs do not exist. Requested=" + productIds
                    + " Found=" + products.stream().map(Product::getId).toList());
        }

        // set products on order (inverse side)
        order.setProducts(products);

        //update owning side too (Product.orders is owning side due to @JoinTable in Product)
        for (Product p : products) {
            if (p.getOrders() == null) p.setOrders(new HashSet<>());
            p.getOrders().add(order);
        }

        // 3) Save order + force join table insert
        Order savedOrder = orderRepository.save(order);

        // saving owning side ensures rows in product_order
        productRepository.saveAll(products);

        return savedOrder;
    }


    public String createCustomerOrder(Order order) {

        // Ensure that the customer ID is provided
        if (order.getCustomer() == null || order.getCustomer().getId() == null) {
            return "Customer ID must be provided!";
        }

        Optional<Customer> existingCustomer = customerRepository.findById(order.getCustomer().getId());

        if (existingCustomer.isPresent()) {
            // Customer exists, associate the order with the customer
            order.setCustomer(existingCustomer.get());  // Link the order to the customer

            orderRepository.save(order);

            return "Order created successfully!";
        } else {
            return "Customer with ID " + order.getCustomer().getId() + " does not exist. Order not created.";
        }
    }

    public Order getOrder(Long id) {
        return orderRepository.findById(id).orElse(null);
    }
}
