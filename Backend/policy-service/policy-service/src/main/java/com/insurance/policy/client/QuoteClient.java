package com.insurance.policy.client;

import com.insurance.policy.dto.QuoteResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import com.insurance.policy.exception.InvalidQuoteException;
@Component
public class QuoteClient {

    private final RestClient restClient;

    public QuoteClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("http://localhost:8091")
                .build();
    }

    public QuoteResponse getQuoteById(Long quoteId) {

        try {
            return restClient.get()
                    .uri("/api/v1/quotes/{id}", quoteId)
                    .retrieve()
                    .body(QuoteResponse.class);

        } catch (org.springframework.web.client.RestClientResponseException ex) {

            throw new InvalidQuoteException(
                    "Invalid quote ID: " + quoteId);
        }
    }
}