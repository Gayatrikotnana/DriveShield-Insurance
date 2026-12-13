package com.insurance.policy.exception;

public class QuoteNotAvailableException extends RuntimeException {

    public QuoteNotAvailableException(String message) {
        super(message);
    }
}