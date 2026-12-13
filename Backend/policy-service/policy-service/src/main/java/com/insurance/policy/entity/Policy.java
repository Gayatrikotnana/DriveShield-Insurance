
package com.insurance.policy.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "policies")
@Data
public class Policy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long quoteId;

    private Long customerId;

    private String policyNumber;

    private LocalDate startDate;

    private LocalDate endDate;

    private BigDecimal premiumAmount;

    private String status;

    private LocalDateTime createdAt;

    private String cancellationReason;

    private LocalDate cancellationDate;

    private String cancellationRemarks;
}
