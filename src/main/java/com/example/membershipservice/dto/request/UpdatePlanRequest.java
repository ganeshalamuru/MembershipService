package com.example.membershipservice.dto.request;

import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class UpdatePlanRequest {
    private String name;

    @Positive(message = "price must be positive")
    private BigDecimal price;

    private String description;

    private Boolean isActive;
}
