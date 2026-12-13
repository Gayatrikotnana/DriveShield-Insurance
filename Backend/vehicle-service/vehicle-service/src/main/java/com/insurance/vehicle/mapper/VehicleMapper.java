
package com.insurance.vehicle.mapper;

import com.insurance.vehicle.dto.VehicleRequest;
import com.insurance.vehicle.dto.VehicleResponse;
import com.insurance.vehicle.entity.Vehicle;
import org.springframework.stereotype.Component;

@Component
public class VehicleMapper {

    // Convert Request DTO into Entity
    public Vehicle toEntity(VehicleRequest request) {

        Vehicle vehicle = new Vehicle();

        vehicle.setCustomerId(request.getCustomerId());
        vehicle.setVin(request.getVin());
        vehicle.setRegistrationNumber(request.getRegistrationNumber());
        vehicle.setVehicleType(request.getVehicleType());
        vehicle.setModel(request.getModel());
        vehicle.setManufacturingYear(request.getManufacturingYear());

        return vehicle;
    }

    // Convert Entity into Response DTO
    public VehicleResponse toResponse(Vehicle vehicle) {

        VehicleResponse response = new VehicleResponse();

        response.setId(vehicle.getId());
        response.setCustomerId(vehicle.getCustomerId());
        response.setVin(vehicle.getVin());
        response.setRegistrationNumber(vehicle.getRegistrationNumber());
        response.setVehicleType(vehicle.getVehicleType());
        response.setModel(vehicle.getModel());
        response.setManufacturingYear(vehicle.getManufacturingYear());
        response.setStatus(vehicle.getStatus());
        response.setCreatedAt(vehicle.getCreatedAt());

        return response;
    }
}
