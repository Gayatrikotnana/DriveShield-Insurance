
package com.insurance.driver.mapper;

import com.insurance.driver.dto.DriverRequest;
import com.insurance.driver.dto.DriverResponse;
import com.insurance.driver.entity.Driver;
import org.springframework.stereotype.Component;

@Component
public class DriverMapper {

    // Convert Request DTO to Entity
    public Driver toEntity(DriverRequest request) {

        Driver driver = new Driver();

        driver.setCustomerId(request.getCustomerId());
        driver.setFullName(request.getFullName());
        driver.setDateOfBirth(request.getDateOfBirth());
        driver.setLicenseNumber(request.getLicenseNumber());
        driver.setLicenseType(request.getLicenseType());
        driver.setLicenseExpiryDate(request.getLicenseExpiryDate());
        driver.setExperienceYears(request.getExperienceYears());

        return driver;
    }

    // Convert Entity to Response DTO
    public DriverResponse toResponse(Driver driver) {

        DriverResponse response = new DriverResponse();

        response.setId(driver.getId());
        response.setCustomerId(driver.getCustomerId());
        response.setFullName(driver.getFullName());
        response.setDateOfBirth(driver.getDateOfBirth());
        response.setLicenseNumber(driver.getLicenseNumber());
        response.setLicenseType(driver.getLicenseType());
        response.setLicenseExpiryDate(driver.getLicenseExpiryDate());
        response.setExperienceYears(driver.getExperienceYears());
        response.setStatus(driver.getStatus());
        response.setCreatedAt(driver.getCreatedAt());

        return response;
    }
}
