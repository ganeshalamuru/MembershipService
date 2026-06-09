package com.example.membershipservice.dto.request;

import com.example.membershipservice.domain.enums.BenefitType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreatePlanBenefitRequest {
    @NotNull(message = "benefitType is required")
    private BenefitType benefitType;

    @NotBlank(message = "benefitKey is required")
    private String benefitKey;

    @NotBlank(message = "benefitValue is required")
    private String benefitValue;

    private String description;
}
