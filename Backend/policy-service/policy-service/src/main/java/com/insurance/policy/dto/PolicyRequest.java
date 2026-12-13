package com.insurance.policy.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.FutureOrPresent;
import java.time.LocalDate;

public class PolicyRequest {

    @NotNull
    private Long quoteId;

    @NotNull
    private Long customerId;

    @NotNull
    @FutureOrPresent
    private LocalDate startDate;

    // Getters and Setters

    public @NotNull Long getQuoteId() {
        return quoteId;
    }

    public void setQuoteId(@NotNull Long quoteId) {
        this.quoteId = quoteId;
    }

    public @NotNull Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(@NotNull Long customerId) {
        this.customerId = customerId;
    }

    public @NotNull @FutureOrPresent LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(@NotNull @FutureOrPresent LocalDate startDate) {
        this.startDate = startDate;
    }
}