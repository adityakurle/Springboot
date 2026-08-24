package com.foodorder.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.foodorder.dto.LoginRequest;
import com.foodorder.entity.Customer;
import com.foodorder.service.CustomerService;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/register")
    public Customer register(
            @RequestBody Customer customer) {

        return customerService.registerCustomer(customer);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestBody LoginRequest request) {

        Customer customer = customerService.login(
                request.getPhone(),
                request.getPassword());

        return ResponseEntity.ok(
                "Login successful. Welcome "
                + customer.getCustomerName());
    }
}
