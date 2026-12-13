
package com.insurance.vehicle.service;

import com.insurance.vehicle.dto.VehicleRequest;
import com.insurance.vehicle.dto.VehicleResponse;
import com.insurance.vehicle.entity.Vehicle;
import com.insurance.vehicle.mapper.VehicleMapper;
import com.insurance.vehicle.repository.VehicleRepository;

import org.springframework.stereotype.Service;
import com.insurance.vehicle.exception.VehicleNotFoundException;
import java.time.LocalDateTime;
import java.util.List;
import com.insurance.vehicle.exception.DuplicateVehicleException;
@Service
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;
    private final VehicleMapper vehicleMapper;

    // Constructor injection
    public VehicleServiceImpl(
            VehicleRepository vehicleRepository,
            VehicleMapper vehicleMapper) {

        this.vehicleRepository = vehicleRepository;
        this.vehicleMapper = vehicleMapper;
    }

    // Register vehicle
    @Override
    public VehicleResponse registerVehicle(VehicleRequest request) {

        if (vehicleRepository.existsByVin(request.getVin())) {
            throw new DuplicateVehicleException("VIN already exists");
        }

        if (vehicleRepository.existsByRegistrationNumber(
                request.getRegistrationNumber())) {
            throw new DuplicateVehicleException(
                    "Registration number already exists");
        }

        Vehicle vehicle = vehicleMapper.toEntity(request);

        vehicle.setStatus("ACTIVE");
        vehicle.setCreatedAt(LocalDateTime.now());

        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        return vehicleMapper.toResponse(savedVehicle);
    }

    // Get vehicle by ID
    @Override
    public VehicleResponse getVehicleById(Long id) {

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() ->
                        new VehicleNotFoundException("Vehicle not found with ID: " + id));

        return vehicleMapper.toResponse(vehicle);
    }

    // Update vehicle
    @Override
    public VehicleResponse updateVehicle(
            Long id, VehicleRequest request) {

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() ->
                        new VehicleNotFoundException("Vehicle not found with ID: " + id));

        if (!vehicle.getVin().equalsIgnoreCase(request.getVin())
                && vehicleRepository.existsByVin(request.getVin())) {
            throw new DuplicateVehicleException("VIN already exists");
        }

        if (!vehicle.getRegistrationNumber().equalsIgnoreCase(
                request.getRegistrationNumber())
                && vehicleRepository.existsByRegistrationNumber(
                request.getRegistrationNumber())) {
            throw new DuplicateVehicleException(
                    "Registration number already exists");
        }

        vehicle.setCustomerId(request.getCustomerId());
        vehicle.setVin(request.getVin());
        vehicle.setRegistrationNumber(request.getRegistrationNumber());
        vehicle.setVehicleType(request.getVehicleType());
        vehicle.setModel(request.getModel());
        vehicle.setManufacturingYear(request.getManufacturingYear());

        Vehicle updatedVehicle = vehicleRepository.save(vehicle);

        return vehicleMapper.toResponse(updatedVehicle);
    }

    // Get vehicles by customer ID
    @Override
    public List<VehicleResponse> getVehiclesByCustomerId(
            Long customerId) {

        return vehicleRepository.findByCustomerId(customerId)
                .stream()
                .map(vehicleMapper::toResponse)
                .toList();
    }

    // Deactivate vehicle
    @Override
    public void deactivateVehicle(Long id) {

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() ->
                        new VehicleNotFoundException("Vehicle not found with ID: " + id));
        vehicle.setStatus("INACTIVE");

        vehicleRepository.save(vehicle);
    }
}
