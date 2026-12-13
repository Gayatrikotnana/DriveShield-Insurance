
package com.insurance.driver.service;

import com.insurance.driver.dto.DriverRequest;
import com.insurance.driver.dto.DriverResponse;
import com.insurance.driver.entity.Driver;
import com.insurance.driver.mapper.DriverMapper;
import com.insurance.driver.repository.DriverRepository;
import com.insurance.driver.exception.DriverNotFoundException;
import com.insurance.driver.exception.DuplicateDriverException;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DriverServiceImpl implements DriverService {

    private final DriverRepository driverRepository;
    private final DriverMapper driverMapper;

    // Constructor injection
    public DriverServiceImpl(
            DriverRepository driverRepository,
            DriverMapper driverMapper) {

        this.driverRepository = driverRepository;
        this.driverMapper = driverMapper;
    }

    // Register driver
    @Override
    public DriverResponse registerDriver(DriverRequest request) {

        if (driverRepository.existsByLicenseNumber(
                request.getLicenseNumber())) {

            throw new DuplicateDriverException(
                    "License number already exists");
        }

        Driver driver = driverMapper.toEntity(request);

        driver.setStatus("ACTIVE");
        driver.setCreatedAt(LocalDateTime.now());

        Driver savedDriver = driverRepository.save(driver);

        return driverMapper.toResponse(savedDriver);
    }

    // Get driver by ID
    @Override
    public DriverResponse getDriverById(Long id) {

        Driver driver = driverRepository.findById(id)
                .orElseThrow(() ->
                        new DriverNotFoundException(
                                "Driver not found with ID: " + id));

        return driverMapper.toResponse(driver);
    }

    // Update driver
    @Override
    public DriverResponse updateDriver(
            Long id, DriverRequest request) {

        Driver driver = driverRepository.findById(id)
                .orElseThrow(() ->
                        new DriverNotFoundException(
                                "Driver not found with ID: " + id));

        if (!driver.getLicenseNumber().equalsIgnoreCase(
                request.getLicenseNumber())
                && driverRepository.existsByLicenseNumber(
                request.getLicenseNumber())) {

            throw new DuplicateDriverException(
                    "License number already exists");
        }

        driver.setCustomerId(request.getCustomerId());
        driver.setFullName(request.getFullName());
        driver.setDateOfBirth(request.getDateOfBirth());
        driver.setLicenseNumber(request.getLicenseNumber());
        driver.setLicenseType(request.getLicenseType());
        driver.setLicenseExpiryDate(request.getLicenseExpiryDate());
        driver.setExperienceYears(request.getExperienceYears());

        Driver updatedDriver = driverRepository.save(driver);

        return driverMapper.toResponse(updatedDriver);
    }

    // Get drivers by customer ID
    @Override
    public List<DriverResponse> getDriversByCustomerId(
            Long customerId) {

        return driverRepository.findByCustomerId(customerId)
                .stream()
                .map(driverMapper::toResponse)
                .toList();
    }

    // Deactivate driver
    @Override
    public void deactivateDriver(Long id) {

        Driver driver = driverRepository.findById(id)
                .orElseThrow(() ->
                        new DriverNotFoundException(
                                "Driver not found with ID: " + id));

        driver.setStatus("INACTIVE");

        driverRepository.save(driver);
    }
}
