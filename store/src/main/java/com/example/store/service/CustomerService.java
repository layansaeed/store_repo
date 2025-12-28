package com.example.store.service;

import com.example.store.model.Address;
import com.example.store.model.Customer;
import com.example.store.model.Order;
import com.example.store.repository.AddressRepository;
import com.example.store.repository.CustomerRepository;
import com.example.store.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomerService {


   @Autowired
    CustomerRepository customerRepository;
   @Autowired
    AddressRepository addressRepository;
   @Autowired
   OrderRepository orderRepository;

    public Customer createCustomer(Customer customer) {
        Customer savedCustomer = customerRepository.save(customer);
        if (customer.getAddress() != null) {
            customer.getAddress().setCustomer(savedCustomer);  // Associate the address with the customer(the customer reference in Address is set to the saved Customer)
            addressRepository.save(customer.getAddress());
        }

        // Ensure that orders are associated with the saved customer
        if (customer.getOrders() != null && !customer.getOrders().isEmpty()) {
            for (Order order : customer.getOrders()) {
                order.setCustomer(savedCustomer);  // Set the customer for each order
            }
            orderRepository.saveAll(customer.getOrders());
        }
        return savedCustomer;
    }

    public Customer getCustomer(Long id) {
        return customerRepository.findById(id).orElse(null);
    }


}
