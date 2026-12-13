
package com.insurance.policy.service;

import com.insurance.policy.dto.PolicyRequest;
import com.insurance.policy.dto.PolicyResponse;
import com.insurance.policy.dto.CancellationRequest;

import java.util.List;

public interface PolicyService {

    PolicyResponse createPolicy(PolicyRequest request);

    PolicyResponse getPolicyById(Long id);

    List<PolicyResponse> getPoliciesByCustomerId(Long customerId);

    List<PolicyResponse> getPoliciesByQuoteId(Long quoteId);

    PolicyResponse cancelPolicy(Long id, CancellationRequest request);
}
