
package com.insurance.vehicle.repository;

import com.insurance.vehicle.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    List<Vehicle> findByCustomerId(Long customerId);

    boolean existsByVin(String vin);

    boolean existsByRegistrationNumber(String registrationNumber);

}
