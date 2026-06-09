package com.example.membershipservice.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class UpdateUserOrdersRequest {
    @NotNull(message = "totalOrderCount is required")
    @Min(value = 0, message = "totalOrderCount must be >= 0")
    private Integer totalOrderCount;

    @NotNull(message = "currentMonthOrderValue is required")
    private BigDecimal currentMonthOrderValue;
}
