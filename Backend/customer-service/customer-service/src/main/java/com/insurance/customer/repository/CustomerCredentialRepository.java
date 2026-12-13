
package com.insurance.customer.repository;

import com.insurance.customer.entity.CustomerCredential;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerCredentialRepository
        extends JpaRepository<CustomerCredential, Long> {

    Optional<CustomerCredential> findByEmail(String email);

    boolean existsByEmail(String email);
}
