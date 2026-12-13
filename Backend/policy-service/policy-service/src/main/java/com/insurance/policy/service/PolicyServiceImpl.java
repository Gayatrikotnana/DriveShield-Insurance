package com.insurance.policy.service;

import com.insurance.policy.client.QuoteClient;
import com.insurance.policy.dto.PolicyRequest;
import com.insurance.policy.dto.PolicyResponse;
import com.insurance.policy.dto.QuoteResponse;
import com.insurance.policy.entity.Policy;
import com.insurance.policy.mapper.PolicyMapper;
import com.insurance.policy.repository.PolicyRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import com.insurance.policy.exception.PolicyNotFoundException;
import com.insurance.policy.exception.QuoteCustomerMismatchException;
import com.insurance.policy.exception.QuoteNotAvailableException;
import com.insurance.policy.exception.DuplicatePolicyException;
import com.insurance.policy.dto.CancellationRequest;
import java.time.LocalDate;
@Service
public class PolicyServiceImpl implements PolicyService {

    private final PolicyRepository policyRepository;
    private final PolicyMapper policyMapper;
    private final QuoteClient quoteClient;

    public PolicyServiceImpl(
            PolicyRepository policyRepository,
            PolicyMapper policyMapper,
            QuoteClient quoteClient) {

        this.policyRepository = policyRepository;
        this.policyMapper = policyMapper;
        this.quoteClient = quoteClient;
    }
    @Override
    public PolicyResponse createPolicy(PolicyRequest request) {

        // 1. Get quote details from Quote Service
        QuoteResponse quote = quoteClient.getQuoteById(request.getQuoteId());

        // 2. Validate quote ownership and status
        if (!quote.getCustomerId().equals(request.getCustomerId())) {
            throw new QuoteCustomerMismatchException(
                    "Quote does not belong to this customer"
            );
        }
        if (policyRepository.existsByQuoteId(request.getQuoteId())) {
            throw new DuplicatePolicyException(
                    "Policy already exists for this quote ID: " + request.getQuoteId()
            );
        }

        if (!"GENERATED".equalsIgnoreCase(quote.getStatus())) {
            throw new QuoteNotAvailableException(
                    "Quote is not available for policy creation"
            );
        }

        // 3. Create Policy entity
        Policy policy = new Policy();

        policy.setQuoteId(quote.getId());
        policy.setCustomerId(quote.getCustomerId());
        policy.setPolicyNumber("POL-" + System.currentTimeMillis());
        policy.setStartDate(request.getStartDate());
        policy.setEndDate(request.getStartDate().plusYears(1));
        policy.setPremiumAmount(quote.getFinalPremium());
        policy.setStatus("ACTIVE");
        policy.setCreatedAt(LocalDateTime.now());

        // 4. Save policy in MySQL
        Policy savedPolicy = policyRepository.save(policy);

        // 5. Convert entity into response DTO
        return policyMapper.toResponse(savedPolicy);
    }

    @Override
    public PolicyResponse getPolicyById(Long id) {

        Policy policy = policyRepository.findById(id)
                .orElseThrow(() ->
                        new PolicyNotFoundException(
                                "Policy not found with ID: " + id));

        return policyMapper.toResponse(policy);
    }

    @Override
    public List<PolicyResponse> getPoliciesByCustomerId(Long customerId) {

        return policyRepository.findByCustomerId(customerId)
                .stream()
                .map(policyMapper::toResponse)
                .toList();
    }

    @Override
    public List<PolicyResponse> getPoliciesByQuoteId(Long quoteId) {

        return policyRepository.findByQuoteId(quoteId)
                .stream()
                .map(policyMapper::toResponse)
                .toList();
    }


    @Override
    public PolicyResponse cancelPolicy(
            Long id,
            CancellationRequest request) {

        // 1. Find the policy
        Policy policy = policyRepository.findById(id)
                .orElseThrow(() ->
                        new PolicyNotFoundException(
                                "Policy not found with ID: " + id));

        // 2. Check policy status
        if (!"ACTIVE".equalsIgnoreCase(policy.getStatus())) {
            throw new IllegalStateException(
                    "Only ACTIVE policies can be cancelled");
        }

        // 3. Update cancellation details
        policy.setStatus("CANCELLED");
        policy.setCancellationReason(
                request.getCancellationReason());
        policy.setCancellationRemarks(
                request.getCancellationRemarks());
        policy.setCancellationDate(LocalDate.now());

        // 4. Save in MySQL
        Policy updatedPolicy = policyRepository.save(policy);

        // 5. Return response
        return policyMapper.toResponse(updatedPolicy);
    }

}