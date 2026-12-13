package com.insurance.payment.service;

import com.insurance.payment.client.PolicyClient;
import com.insurance.payment.dto.PaymentRequest;
import com.insurance.payment.dto.PaymentResponse;
import com.insurance.payment.dto.PolicyResponse;
import com.insurance.payment.entity.Payment;
import com.insurance.payment.mapper.PaymentMapper;
import com.insurance.payment.repository.PaymentRepository;
import com.insurance.payment.exception.CustomerPolicyMismatchException;
import org.springframework.stereotype.Service;
import com.insurance.payment.exception.PaymentNotFoundException;
import java.time.LocalDateTime;
import java.util.UUID;
import java.util.List;
import com.insurance.payment.exception.DuplicatePaymentException;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final PolicyClient policyClient;
    private final PaymentMapper paymentMapper;

    public PaymentServiceImpl(
            PaymentRepository paymentRepository,
            PolicyClient policyClient,
            PaymentMapper paymentMapper) {
        this.paymentRepository = paymentRepository;
        this.policyClient = policyClient;
        this.paymentMapper = paymentMapper;
    }

    @Override
    public PaymentResponse makePayment(PaymentRequest request) {

        PolicyResponse policy =
                policyClient.getPolicyById(request.getPolicyId());

        if (paymentRepository.existsByPolicyIdAndPaymentStatus(
                request.getPolicyId(), "SUCCESS")) {

            throw new DuplicatePaymentException(
                    "Payment already completed for policy ID: "
                            + request.getPolicyId());
        }

        Payment payment = new Payment();

        payment.setPolicyId(policy.getId());
        payment.setCustomerId(policy.getCustomerId());
        payment.setAmount(policy.getPremiumAmount());
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setPaymentStatus("SUCCESS");
        payment.setTransactionId("TXN-" + UUID.randomUUID());
        payment.setPaymentDate(LocalDateTime.now());
        payment.setCreatedAt(LocalDateTime.now());

        Payment savedPayment = paymentRepository.save(payment);

        return paymentMapper.toResponse(savedPayment);
    }

    public PaymentResponse getPaymentById(Long id) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() ->
                        new PaymentNotFoundException(
                                "Payment not found with ID: " + id));

        return paymentMapper.toResponse(payment);
    }
    @Override
    public List<PaymentResponse> getPaymentsByPolicyId(Long policyId) {

        return paymentRepository.findByPolicyId(policyId)
                .stream()
                .map(paymentMapper::toResponse)
                .toList();
    }
    @Override
    public PaymentResponse updatePayment(Long id, PaymentRequest request) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() ->
                        new PaymentNotFoundException(
                                "Payment not found with ID: " + id));

        PolicyResponse policy =
                policyClient.getPolicyById(request.getPolicyId());

        if (!policy.getCustomerId().equals(request.getCustomerId())) {
            throw new CustomerPolicyMismatchException(
                    "Customer does not belong to this policy");
        }

        payment.setPolicyId(policy.getId());
        payment.setCustomerId(policy.getCustomerId());
        payment.setAmount(policy.getPremiumAmount());
        payment.setPaymentMethod(request.getPaymentMethod());

        Payment updatedPayment = paymentRepository.save(payment);

        return paymentMapper.toResponse(updatedPayment);
    }
    @Override
    public void deletePayment(Long id) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() ->
                        new PaymentNotFoundException(
                                "Payment not found with ID: " + id));

        paymentRepository.delete(payment);
    }
}