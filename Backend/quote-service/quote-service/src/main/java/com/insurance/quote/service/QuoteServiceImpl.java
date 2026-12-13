
package com.insurance.quote.service;

import com.insurance.quote.dto.QuoteRequest;
import com.insurance.quote.dto.QuoteResponse;
import com.insurance.quote.entity.Quote;
import com.insurance.quote.mapper.QuoteMapper;
import com.insurance.quote.repository.QuoteRepository;
import com.insurance.quote.exception.QuoteNotFoundException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class QuoteServiceImpl implements QuoteService {

    private final QuoteRepository quoteRepository;
    private final QuoteMapper quoteMapper;

    public QuoteServiceImpl(
            QuoteRepository quoteRepository,
            QuoteMapper quoteMapper) {

        this.quoteRepository = quoteRepository;
        this.quoteMapper = quoteMapper;
    }

    @Override
    public QuoteResponse generateQuote(QuoteRequest request) {

        // Step 1: Calculate base premium (2% of vehicle value)
        BigDecimal basePremium = request.getVehicleValue()
                .multiply(new BigDecimal("0.02"));

        // Step 2: Calculate risk adjustment
        BigDecimal riskAdjustment;

        if (request.getDriverExperienceYears() < 2) {
            riskAdjustment = new BigDecimal("2000");
        } else if (request.getDriverExperienceYears() < 5) {
            riskAdjustment = new BigDecimal("1000");
        } else {
            riskAdjustment = BigDecimal.ZERO;
        }

        // Step 3: Calculate final premium
        BigDecimal finalPremium = basePremium.add(riskAdjustment);

        // Step 4: Convert request into entity
        Quote quote = quoteMapper.toEntity(request);

        quote.setBasePremium(basePremium);
        quote.setRiskAdjustment(riskAdjustment);
        quote.setFinalPremium(finalPremium);
        quote.setStatus("GENERATED");
        quote.setCreatedAt(LocalDateTime.now());

        // Step 5: Save quote in database
        Quote savedQuote = quoteRepository.save(quote);

        // Step 6: Convert saved entity into response
        return quoteMapper.toResponse(savedQuote);
    }


    @Override
    public QuoteResponse getQuoteById(Long id) {

        Quote quote = quoteRepository.findById(id)
                .orElseThrow(() ->
                        new QuoteNotFoundException(
                                "Quote not found with ID: " + id));

        return quoteMapper.toResponse(quote);
    }


    @Override
    public List<QuoteResponse> getQuotesByCustomerId(Long customerId) {

        return quoteRepository.findByCustomerId(customerId)
                .stream()
                .map(quoteMapper::toResponse)
                .toList();
    }
}
