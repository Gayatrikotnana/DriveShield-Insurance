
package com.insurance.policy.mapper;

import com.insurance.policy.dto.PolicyResponse;
import com.insurance.policy.entity.Policy;
import org.springframework.stereotype.Component;

@Component
public class PolicyMapper {

    public PolicyResponse toResponse(Policy policy) {

        PolicyResponse response = new PolicyResponse();

        response.setId(policy.getId());
        response.setQuoteId(policy.getQuoteId());
        response.setCustomerId(policy.getCustomerId());
        response.setPolicyNumber(policy.getPolicyNumber());
        response.setStartDate(policy.getStartDate());
        response.setEndDate(policy.getEndDate());
        response.setPremiumAmount(policy.getPremiumAmount());
        response.setStatus(policy.getStatus());
        response.setCreatedAt(policy.getCreatedAt());

        response.setCancellationReason(policy.getCancellationReason());
        response.setCancellationDate(policy.getCancellationDate());
        response.setCancellationRemarks(policy.getCancellationRemarks());

        return response;
    }
}
