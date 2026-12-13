package com.insurance.payment.exception;

public class CustomerPolicyMismatchException extends RuntimeException {

    public CustomerPolicyMismatchException(String message) {
        super(message);
    }
}