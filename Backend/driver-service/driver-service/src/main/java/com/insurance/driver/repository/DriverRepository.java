
package com.insurance.driver.repository;

import com.insurance.driver.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {

    List<Driver> findByCustomerId(Long customerId);

    boolean existsByLicenseNumber(String licenseNumber);
}
