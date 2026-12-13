
package com.insurance.driver.service;

import com.insurance.driver.dto.DriverRequest;
import com.insurance.driver.dto.DriverResponse;

import java.util.List;

public interface DriverService {

    DriverResponse registerDriver(DriverRequest request);

    DriverResponse getDriverById(Long id);

    DriverResponse updateDriver(Long id, DriverRequest request);

    List<DriverResponse> getDriversByCustomerId(Long customerId);

    void deactivateDriver(Long id);
}
