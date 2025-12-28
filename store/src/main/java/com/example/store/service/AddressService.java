package com.example.store.service;

import com.example.store.model.Address;
import com.example.store.model.Customer;
import com.example.store.repository.AddressRepository;
import com.example.store.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AddressService {

    @Autowired
    CustomerRepository customerRepository;
    @Autowired
    AddressRepository addressRepository;

    public String createCustomerAddress(Address address) {
        if (address.getCustomer() == null || address.getCustomer().getId() == null) {
            return "Customer ID must be provided!";
        }

        Optional<Customer> existingCustomer = customerRepository.findById(address.getCustomer().getId());

        if (existingCustomer.isPresent()) {
            //This step establishes the association between the Address and the Customer.
            // Customer exists, so we can set the customer to the address.
            // The Address now "knows" which Customer it belongs to
            address.setCustomer(existingCustomer.get());
            addressRepository.save(address);

            return "CustomerAddress created successfully!";
        } else {
            return "Customer with ID " + address.getCustomer().getId() + " does not exist. Address not created.";
        }
    }
}

