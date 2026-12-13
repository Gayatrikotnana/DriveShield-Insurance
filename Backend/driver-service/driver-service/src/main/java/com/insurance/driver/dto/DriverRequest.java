
package com.insurance.driver.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class DriverRequest {

    @NotNull(message = "Customer ID is required")
    private Long customerId;

    @NotBlank(message = "Full name is required")
    private String fullName;

    @NotNull(message = "Date of birth is required")
    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;

    @NotBlank(message = "License number is required")
    private String licenseNumber;

    @NotBlank(message = "License type is required")
    private String licenseType;

    @NotNull(message = "License expiry date is required")
    @Future(message = "License must not be expired")
    private LocalDate licenseExpiryDate;

    @NotNull(message = "Experience years is required")
    @PositiveOrZero(message = "Experience cannot be negative")
    private Integer experienceYears;

    // Getters and Setters

    public @NotNull(message = "Customer ID is required") Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(@NotNull(message = "Customer ID is required") Long customerId) {
        this.customerId = customerId;
    }

    public @NotBlank(message = "Full name is required") String getFullName() {
        return fullName;
    }

    public void setFullName(@NotBlank(message = "Full name is required") String fullName) {
        this.fullName = fullName;
    }

    public @NotNull(message = "Date of birth is required") @Past(message = "Date of birth must be in the past") LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(@NotNull(message = "Date of birth is required") @Past(message = "Date of birth must be in the past") LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public @NotBlank(message = "License number is required") String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(@NotBlank(message = "License number is required") String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public @NotBlank(message = "License type is required") String getLicenseType() {
        return licenseType;
    }

    public void setLicenseType(@NotBlank(message = "License type is required") String licenseType) {
        this.licenseType = licenseType;
    }

    public @NotNull(message = "License expiry date is required") @Future(message = "License must not be expired") LocalDate getLicenseExpiryDate() {
        return licenseExpiryDate;
    }

    public void setLicenseExpiryDate(@NotNull(message = "License expiry date is required") @Future(message = "License must not be expired") LocalDate licenseExpiryDate) {
        this.licenseExpiryDate = licenseExpiryDate;
    }

    public @NotNull(message = "Experience years is required") @PositiveOrZero(message = "Experience cannot be negative") Integer getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(@NotNull(message = "Experience years is required") @PositiveOrZero(message = "Experience cannot be negative") Integer experienceYears) {
        this.experienceYears = experienceYears;
    }
}
