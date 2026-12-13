package com.insurance.payment.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class PaymentRequest {

    @NotNull
    private Long policyId;

    @NotNull
    private Long customerId;

    @NotBlank
    private String paymentMethod;
}