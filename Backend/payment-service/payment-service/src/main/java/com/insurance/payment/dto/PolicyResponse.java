package com.insurance.payment.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class PolicyResponse {

    private Long id;
    private Long customerId;
    private String policyNumber;
    private BigDecimal premiumAmount;
    private String status;
}