package com.example.membershipservice.dto.request;

import com.example.membershipservice.domain.enums.MembershipTier;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SubscribeRequest {
    @NotBlank(message = "externalUserId is required")
    private String externalUserId;

    @NotNull(message = "planId is required")
    private Long planId;

    @NotNull(message = "tier is required")
    private MembershipTier tier;

    private Boolean autoRenew = false;
}
