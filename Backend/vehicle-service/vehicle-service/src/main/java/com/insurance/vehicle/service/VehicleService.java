
package com.insurance.vehicle.service;

import com.insurance.vehicle.dto.VehicleRequest;
import com.insurance.vehicle.dto.VehicleResponse;

import java.util.List;

public interface VehicleService {

    VehicleResponse registerVehicle(VehicleRequest request);

    VehicleResponse getVehicleById(Long id);

    VehicleResponse updateVehicle(Long id, VehicleRequest request);

    List<VehicleResponse> getVehiclesByCustomerId(Long customerId);

    void deactivateVehicle(Long id);

}
