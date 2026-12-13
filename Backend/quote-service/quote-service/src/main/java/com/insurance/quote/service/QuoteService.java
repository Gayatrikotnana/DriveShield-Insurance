
package com.insurance.quote.service;

import com.insurance.quote.dto.QuoteRequest;
import com.insurance.quote.dto.QuoteResponse;

import java.util.List;

public interface QuoteService {

    QuoteResponse generateQuote(QuoteRequest request);

    QuoteResponse getQuoteById(Long id);

    List<QuoteResponse> getQuotesByCustomerId(Long customerId);

}
