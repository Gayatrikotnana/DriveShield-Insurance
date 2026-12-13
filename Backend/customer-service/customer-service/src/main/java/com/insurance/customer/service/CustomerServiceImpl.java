package com.insurance.customer.service;

import com.insurance.customer.dto.CustomerRequest;
import com.insurance.customer.dto.CustomerResponse;
import com.insurance.customer.entity.Customer;
import com.insurance.customer.mapper.CustomerMapper;
import com.insurance.customer.repository.CustomerRepository;
import com.insurance.customer.exception.CustomerNotFoundException;
import com.insurance.customer.exception.DuplicateCustomerException;
import com.insurance.customer.entity.CustomerCredential;
import com.insurance.customer.repository.CustomerCredentialRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import com.insurance.customer.dto.LoginRequest;
import com.insurance.customer.entity.Customer;
import com.insurance.customer.entity.CustomerCredential;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    private final CustomerCredentialRepository credentialRepository;
    private final PasswordEncoder passwordEncoder;
    // Constructor injection
    public CustomerServiceImpl(
            CustomerRepository customerRepository,
            CustomerMapper customerMapper,
            CustomerCredentialRepository credentialRepository,
            PasswordEncoder passwordEncoder) {

        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
        this.credentialRepository = credentialRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Register customer
    @Override
    @Transactional
    public CustomerResponse registerCustomer(CustomerRequest request) {

        if (customerRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateCustomerException("Email already exists");
        }

        if (request.getPassword() == null ||
                request.getPassword().isBlank()) {
            throw new IllegalArgumentException("Password is required");
        }

        Customer customer = customerMapper.toEntity(request);

        customer.setStatus("ACTIVE");
        customer.setCreatedAt(LocalDateTime.now());

        Customer savedCustomer = customerRepository.save(customer);

        CustomerCredential credential = new CustomerCredential();
        credential.setEmail(savedCustomer.getEmail());
        credential.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        credentialRepository.save(credential);

        return customerMapper.toResponse(savedCustomer);
    }

    // Get customer by ID
    @Override
    public CustomerResponse getCustomerById(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with ID: " + id));

        return customerMapper.toResponse(customer);
    }

    // Update customer
    @Override
    public CustomerResponse updateCustomer(
            Long id, CustomerRequest request) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with ID: " + id));

        if (!customer.getEmail().equalsIgnoreCase(request.getEmail())
                && customerRepository.existsByEmail(request.getEmail())) {

            throw new DuplicateCustomerException(
                    "Email already exists");
        }

        customer.setFullName(request.getFullName());
        customer.setEmail(request.getEmail());
        customer.setPhoneNumber(request.getPhoneNumber());
        customer.setDateOfBirth(request.getDateOfBirth());
        customer.setAddress(request.getAddress());
        customer.setCity(request.getCity());
        customer.setState(request.getState());
        customer.setPincode(request.getPincode());

        Customer updatedCustomer = customerRepository.save(customer);

        return customerMapper.toResponse(updatedCustomer);
    }

    // Get all customers
    @Override
    public List<CustomerResponse> getAllCustomers() {

        return customerRepository.findAll()
                .stream()
                .map(customerMapper::toResponse)
                .toList();
    }

    // Deactivate customer
    @Override
    public void deactivateCustomer(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with ID: " + id));

        customer.setStatus("INACTIVE");

        customerRepository.save(customer);
    }
    @Override
    public CustomerResponse loginCustomer(LoginRequest request) {

        CustomerCredential credential = credentialRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid email or password"));

        boolean passwordMatches = passwordEncoder.matches(
                request.getPassword(),
                credential.getPassword()
        );

        if (!passwordMatches) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        Customer customer = customerRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new IllegalArgumentException("Customer not found"));

        if (!"ACTIVE".equals(customer.getStatus())) {
            throw new IllegalArgumentException("Customer account is inactive");
        }

        return customerMapper.toResponse(customer);
    }
}