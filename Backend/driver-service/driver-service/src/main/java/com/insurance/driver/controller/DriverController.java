
package com.insurance.driver.controller;

import com.insurance.driver.dto.DriverRequest;
import com.insurance.driver.dto.DriverResponse;
import com.insurance.driver.service.DriverService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;



import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/v1/drivers")
public class DriverController {

    private final DriverService driverService;

    // Constructor injection
    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    // Register driver
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DriverResponse registerDriver(
            @Valid @RequestBody DriverRequest request) {

        return driverService.registerDriver(request);
    }

    // Get driver by ID
    @GetMapping("/{id}")
    public DriverResponse getDriverById(
            @PathVariable Long id) {

        return driverService.getDriverById(id);
    }

    // Update driver
    @PutMapping("/{id}")
    public DriverResponse updateDriver(
            @PathVariable Long id,
            @Valid @RequestBody DriverRequest request) {

        return driverService.updateDriver(id, request);
    }

    // Get drivers by customer ID
    @GetMapping("/customer/{customerId}")
    public List<DriverResponse> getDriversByCustomerId(
            @PathVariable Long customerId) {

        return driverService.getDriversByCustomerId(customerId);
    }

    // Deactivate driver
    @PatchMapping("/{id}/status")
    public String deactivateDriver(
            @PathVariable Long id) {

        driverService.deactivateDriver(id);

        return "Driver deactivated successfully";
    }
}
