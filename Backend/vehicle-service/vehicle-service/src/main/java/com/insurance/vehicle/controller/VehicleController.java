package com.insurance.vehicle.controller;

import com.insurance.vehicle.dto.VehicleRequest;
import com.insurance.vehicle.dto.VehicleResponse;
import com.insurance.vehicle.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/v1/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehicleResponse registerVehicle(
            @Valid @RequestBody VehicleRequest request) {
        return vehicleService.registerVehicle(request);
    }

    @GetMapping("/{id}")
    public VehicleResponse getVehicleById(@PathVariable Long id) {
        return vehicleService.getVehicleById(id);
    }

    @PutMapping("/{id}")
    public VehicleResponse updateVehicle(
            @PathVariable Long id,
            @Valid @RequestBody VehicleRequest request) {
        return vehicleService.updateVehicle(id, request);
    }

    @GetMapping("/customer/{customerId}")
    public List<VehicleResponse> getVehiclesByCustomerId(
            @PathVariable Long customerId) {
        return vehicleService.getVehiclesByCustomerId(customerId);
    }

    @PatchMapping("/{id}/status")
    public String deactivateVehicle(@PathVariable Long id) {
        vehicleService.deactivateVehicle(id);
        return "Vehicle deactivated successfully";
    }
}