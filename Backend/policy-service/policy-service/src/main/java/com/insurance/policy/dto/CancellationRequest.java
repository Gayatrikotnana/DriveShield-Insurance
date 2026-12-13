
package com.insurance.policy.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CancellationRequest {

    @NotBlank(message = "Cancellation reason is required")
    private String cancellationReason;

    private String cancellationRemarks;
}
