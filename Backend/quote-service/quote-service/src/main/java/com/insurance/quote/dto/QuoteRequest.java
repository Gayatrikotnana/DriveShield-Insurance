
package com.insurance.quote.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public class QuoteRequest {

    @NotNull
    private Long customerId;

    @NotNull
    private Long vehicleId;

    @NotNull
    private Long driverId;

    @NotNull
    @Positive
    private BigDecimal vehicleValue;

    @NotNull
    @PositiveOrZero
    private Integer driverExperienceYears;

    // Generate Getters and Setters

    public @NotNull Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(@NotNull Long customerId) {
        this.customerId = customerId;
    }

    public @NotNull Long getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(@NotNull Long vehicleId) {
        this.vehicleId = vehicleId;
    }

    public @NotNull Long getDriverId() {
        return driverId;
    }

    public void setDriverId(@NotNull Long driverId) {
        this.driverId = driverId;
    }

    public @NotNull @Positive BigDecimal getVehicleValue() {
        return vehicleValue;
    }

    public void setVehicleValue(@NotNull @Positive BigDecimal vehicleValue) {
        this.vehicleValue = vehicleValue;
    }

    public @NotNull @PositiveOrZero Integer getDriverExperienceYears() {
        return driverExperienceYears;
    }

    public void setDriverExperienceYears(@NotNull @PositiveOrZero Integer driverExperienceYears) {
        this.driverExperienceYears = driverExperienceYears;
    }
}
