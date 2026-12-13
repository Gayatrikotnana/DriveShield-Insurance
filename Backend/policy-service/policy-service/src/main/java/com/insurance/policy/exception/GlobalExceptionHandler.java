package com.insurance.policy.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.insurance.policy.exception.InvalidQuoteException;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(PolicyNotFoundException.class)
    public ResponseEntity<Map<String, String>> handlePolicyNotFound(
            PolicyNotFoundException ex) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", ex.getMessage()));
    }
    @ExceptionHandler(InvalidQuoteException.class)
    public ResponseEntity<Map<String, String>> handleInvalidQuote(
            InvalidQuoteException ex) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", ex.getMessage()));
    }
    @ExceptionHandler(QuoteCustomerMismatchException.class)
    public ResponseEntity<Map<String, String>> handleQuoteCustomerMismatch(
            QuoteCustomerMismatchException ex) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", ex.getMessage()));
    }
    @ExceptionHandler(QuoteNotAvailableException.class)
    public ResponseEntity<Map<String, String>> handleQuoteNotAvailable(
            QuoteNotAvailableException ex) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", ex.getMessage()));
    }
    @ExceptionHandler(DuplicatePolicyException.class)
    public ResponseEntity<Map<String, String>> handleDuplicatePolicy(
            DuplicatePolicyException ex) {

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(Map.of("error", ex.getMessage()));
    }
}