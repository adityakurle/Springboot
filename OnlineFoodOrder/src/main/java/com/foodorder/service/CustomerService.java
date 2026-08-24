package com.foodorder.service;

import org.springframework.stereotype.Service;

import com.foodorder.entity.Customer;
import com.foodorder.repository.CustomerRepository;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer registerCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    public Customer login(String phone, String password) {

        return customerRepository
                .findByPhoneAndPassword(phone, password)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Invalid phone number or password"));
    }
}
