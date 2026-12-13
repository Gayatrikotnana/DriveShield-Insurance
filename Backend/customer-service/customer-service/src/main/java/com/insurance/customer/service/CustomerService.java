package com.insurance.customer.service;

import com.insurance.customer.dto.CustomerRequest;
import com.insurance.customer.dto.CustomerResponse;
import com.insurance.customer.dto.LoginRequest;
import java.util.List;

public interface CustomerService {

    CustomerResponse registerCustomer(CustomerRequest request);

    CustomerResponse getCustomerById(Long id);
    CustomerResponse loginCustomer(LoginRequest request);
    CustomerResponse updateCustomer(Long id, CustomerRequest request);

    List<CustomerResponse> getAllCustomers();

    void deactivateCustomer(Long id);
}