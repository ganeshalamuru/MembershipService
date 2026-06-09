package com.example.membershipservice.dto.response;

import com.example.membershipservice.domain.entity.MembershipSubscription;
import com.example.membershipservice.domain.enums.MembershipTier;
import com.example.membershipservice.domain.enums.SubscriptionStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Data
@Builder
public class SubscriptionResponse {
    private Long subscriptionId;
    private Long userId;
    private String userExternalId;
    private Long planId;
    private String planName;
    private MembershipTier tier;
    private MembershipTier previousTier;
    private SubscriptionStatus status;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean autoRenew;
    private BigDecimal priceAtSubscription;
    private LocalDateTime cancelledAt;
    private String cancellationReason;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<PlanBenefitResponse> benefits;

    public static SubscriptionResponse from(MembershipSubscription s) {
        List<PlanBenefitResponse> benefits = s.getPlan().getBenefits() == null ? List.of() :
                s.getPlan().getBenefits().stream()
                        .filter(b -> Boolean.TRUE.equals(b.getIsActive()))
                        .map(PlanBenefitResponse::from)
                        .collect(Collectors.toList());
        return SubscriptionResponse.builder()
                .subscriptionId(s.getId())
                .userId(s.getUser().getId())
                .userExternalId(s.getUser().getExternalUserId())
                .planId(s.getPlan().getId())
                .planName(s.getPlan().getName())
                .tier(s.getTier())
                .previousTier(s.getPreviousTier())
                .status(s.getStatus())
                .startDate(s.getStartDate())
                .endDate(s.getEndDate())
                .autoRenew(s.getAutoRenew())
                .priceAtSubscription(s.getPriceAtSubscription())
                .cancelledAt(s.getCancelledAt())
                .cancellationReason(s.getCancellationReason())
                .createdAt(s.getCreatedAt())
                .updatedAt(s.getUpdatedAt())
                .benefits(benefits)
                .build();
    }
}
