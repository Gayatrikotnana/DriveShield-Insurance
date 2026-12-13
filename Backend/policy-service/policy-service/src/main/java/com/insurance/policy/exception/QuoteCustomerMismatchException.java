package com.insurance.policy.exception;

public class QuoteCustomerMismatchException extends RuntimeException {

    public QuoteCustomerMismatchException(String message) {
        super(message);
    }
}