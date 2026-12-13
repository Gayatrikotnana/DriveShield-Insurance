
package com.insurance.quote.controller;

import com.insurance.quote.dto.QuoteRequest;
import com.insurance.quote.dto.QuoteResponse;
import com.insurance.quote.service.QuoteService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/v1/quotes")
public class QuoteController {

    private final QuoteService quoteService;

    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    // Generate a new insurance quote
    @PostMapping
    public ResponseEntity<QuoteResponse> generateQuote(
            @Valid @RequestBody QuoteRequest request) {

        QuoteResponse response = quoteService.generateQuote(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get quote by ID
    @GetMapping("/{id}")
    public ResponseEntity<QuoteResponse> getQuoteById(
            @PathVariable Long id) {

        return ResponseEntity.ok(quoteService.getQuoteById(id));
    }

    // Get all quotes for a customer
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<QuoteResponse>> getQuotesByCustomerId(
            @PathVariable Long customerId) {

        return ResponseEntity.ok(
                quoteService.getQuotesByCustomerId(customerId));
    }
}
