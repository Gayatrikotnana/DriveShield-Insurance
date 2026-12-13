
package com.insurance.policy.controller;

import com.insurance.policy.dto.PolicyRequest;
import com.insurance.policy.dto.PolicyResponse;
import com.insurance.policy.dto.CancellationRequest;
import com.insurance.policy.service.PolicyService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/v1/policies")
public class PolicyController {

    private final PolicyService policyService;

    public PolicyController(PolicyService policyService) {
        this.policyService = policyService;
    }

    // Create Policy
    @PostMapping
    public ResponseEntity<PolicyResponse> createPolicy(
            @Valid @RequestBody PolicyRequest request) {

        PolicyResponse response = policyService.createPolicy(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get Policy by ID
    @GetMapping("/{id}")
    public ResponseEntity<PolicyResponse> getPolicyById(
            @PathVariable Long id) {

        return ResponseEntity.ok(policyService.getPolicyById(id));
    }

    // Get Policies by Customer ID
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<PolicyResponse>> getPoliciesByCustomerId(
            @PathVariable Long customerId) {

        return ResponseEntity.ok(
                policyService.getPoliciesByCustomerId(customerId));
    }

    // Get Policies by Quote ID
    @GetMapping("/quote/{quoteId}")
    public ResponseEntity<List<PolicyResponse>> getPoliciesByQuoteId(
            @PathVariable Long quoteId) {

        return ResponseEntity.ok(
                policyService.getPoliciesByQuoteId(quoteId));
    }

    // Cancel Policy
    @PutMapping("/{id}/cancel")
    public PolicyResponse cancelPolicy(
            @PathVariable Long id,
            @Valid @RequestBody CancellationRequest request) {

        return policyService.cancelPolicy(id, request);
    }
}
