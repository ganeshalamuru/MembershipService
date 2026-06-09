package com.example.membershipservice.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class UpdateTierConfigRequest {
    @NotNull(message = "minOrderCount is required")
    @Min(value = 0, message = "minOrderCount must be >= 0")
    private Integer minOrderCount;

    @NotNull(message = "minMonthlyOrderValue is required")
    private BigDecimal minMonthlyOrderValue;

    // Comma-separated cohort names, e.g. "VIP,CORPORATE". Null = all cohorts eligible.
    private String eligibleCohorts;

    @NotBlank(message = "displayName is required")
    private String displayName;

    private String displayDescription;
}
