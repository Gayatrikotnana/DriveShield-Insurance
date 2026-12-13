package com.insurance.payment.client;

import com.insurance.payment.dto.PolicyResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import com.insurance.payment.exception.PolicyNotFoundException;
import org.springframework.web.client.HttpClientErrorException;

@Component
public class PolicyClient {

    private final RestClient restClient;

    public PolicyClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public PolicyResponse getPolicyById(Long policyId) {

        try {
            return restClient.get()
                    .uri("http://localhost:8092/api/v1/policies/{id}", policyId)
                    .retrieve()
                    .body(PolicyResponse.class);

        } catch (HttpClientErrorException.NotFound ex) {
            throw new PolicyNotFoundException(
                    "Policy not found with ID: " + policyId);
        }
    }
}