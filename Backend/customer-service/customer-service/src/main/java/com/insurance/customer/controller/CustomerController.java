package com.insurance.customer.controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import com.insurance.customer.dto.CustomerRequest;
import com.insurance.customer.dto.CustomerResponse;
import com.insurance.customer.service.CustomerService;

import jakarta.validation.Valid;
import com.insurance.customer.dto.LoginRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private final CustomerService customerService;

    // Constructor injection
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // Register customer
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponse registerCustomer(
            @Valid @RequestBody CustomerRequest request) {

        return customerService.registerCustomer(request);
    }

    // Get customer by ID
    @GetMapping("/{id}")
    public CustomerResponse getCustomerById(
            @PathVariable Long id) {

        return customerService.getCustomerById(id);
    }

    // Update customer
    @PutMapping("/{id}")
    public CustomerResponse updateCustomer(
            @PathVariable Long id,
            @Valid @RequestBody CustomerRequest request) {

        return customerService.updateCustomer(id, request);
    }

    // Get all customers
    @GetMapping
    public List<CustomerResponse> getAllCustomers() {

        return customerService.getAllCustomers();
    }

    // Deactivate customer
    @PatchMapping("/{id}/status")
    public String deactivateCustomer(
            @PathVariable Long id) {

        customerService.deactivateCustomer(id);

        return "Customer deactivated successfully";
    }
    @PostMapping("/login")
    public CustomerResponse loginCustomer(
            @RequestBody LoginRequest request) {

        return customerService.loginCustomer(request);
    }
}