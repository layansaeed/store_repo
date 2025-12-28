package com.example.store.controller;

import com.example.store.model.Customer;
import com.example.store.repository.CustomerRepository;
import com.example.store.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    @Autowired
    CustomerService customerService;

    @PostMapping("/create")
    public Customer addCustomer(@RequestBody Customer customer){

        return  customerService.createCustomer(customer);
    }


}

 /*
     relationship between the Customer and the Address is only set by calling
     customer.getAddress().setCustomer(newCustomer), but the Address object itself
     has not been persisted at this point.
    Spring auto handles the saving of both entities in the correct order when you call using   customer.getAddress().setCustomer(customer);
    The Address will be saved first, and the Customer will be saved afterward,
     and they will be correctly associated because of the cascading configuration.
     */