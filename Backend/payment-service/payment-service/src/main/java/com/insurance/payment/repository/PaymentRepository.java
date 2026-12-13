package com.insurance.payment.repository;

import com.insurance.payment.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByPolicyId(Long policyId);

    boolean existsByPolicyIdAndPaymentStatus(
            Long policyId, String paymentStatus);
}
