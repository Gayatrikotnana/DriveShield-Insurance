package com.insurance.payment.service;

import com.insurance.payment.dto.PaymentRequest;
import com.insurance.payment.dto.PaymentResponse;
import java.util.List;
public interface PaymentService {

    PaymentResponse makePayment(PaymentRequest request);

    PaymentResponse getPaymentById(Long paymentId);
    List<PaymentResponse> getPaymentsByPolicyId(Long policyId);
    PaymentResponse updatePayment(Long id, PaymentRequest request);
    void deletePayment(Long id);
}