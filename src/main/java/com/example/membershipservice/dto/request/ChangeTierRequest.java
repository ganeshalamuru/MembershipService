package com.example.membershipservice.dto.request;

import com.example.membershipservice.domain.enums.MembershipTier;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ChangeTierRequest {
    @NotNull(message = "targetTier is required")
    private MembershipTier targetTier;
}
