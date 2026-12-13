
package com.insurance.quote.mapper;

import com.insurance.quote.dto.QuoteRequest;
import com.insurance.quote.dto.QuoteResponse;
import com.insurance.quote.entity.Quote;
import org.springframework.stereotype.Component;
@Component
public class QuoteMapper {

    public Quote toEntity(QuoteRequest request) {

        Quote quote = new Quote();

        quote.setCustomerId(request.getCustomerId());
        quote.setVehicleId(request.getVehicleId());
        quote.setDriverId(request.getDriverId());
        quote.setVehicleValue(request.getVehicleValue());

        return quote;
    }

    public QuoteResponse toResponse(Quote quote) {

        QuoteResponse response = new QuoteResponse();

        response.setId(quote.getId());
        response.setCustomerId(quote.getCustomerId());
        response.setVehicleId(quote.getVehicleId());
        response.setDriverId(quote.getDriverId());
        response.setVehicleValue(quote.getVehicleValue());
        response.setBasePremium(quote.getBasePremium());
        response.setRiskAdjustment(quote.getRiskAdjustment());
        response.setFinalPremium(quote.getFinalPremium());
        response.setStatus(quote.getStatus());
        response.setCreatedAt(quote.getCreatedAt());

        return response;
    }
}
