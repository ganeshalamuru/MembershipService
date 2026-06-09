package com.example.membershipservice.dto.response;

import com.example.membershipservice.domain.entity.MembershipSubscription;
import com.example.membershipservice.domain.enums.MembershipTier;
import com.example.membershipservice.domain.enums.SubscriptionStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Data
@Builder
public class CurrentMembershipResponse {
    private Long subscriptionId;
    private Long userId;
    private String userExternalId;
    private MembershipTier tier;
    private SubscriptionStatus status;
    private String planName;
    private BigDecimal priceAtSubscription;
    private LocalDate startDate;
    private LocalDate endDate;
    private Long daysRemaining;
    private Boolean autoRenew;
    private List<PlanBenefitResponse> benefits;

    public static CurrentMembershipResponse from(MembershipSubscription s) {
        long daysRemaining = ChronoUnit.DAYS.between(LocalDate.now(), s.getEndDate());
        List<PlanBenefitResponse> benefits = s.getPlan().getBenefits() == null ? List.of() :
                s.getPlan().getBenefits().stream()
                        .filter(b -> Boolean.TRUE.equals(b.getIsActive()))
                        .map(PlanBenefitResponse::from)
                        .collect(Collectors.toList());
        return CurrentMembershipResponse.builder()
                .subscriptionId(s.getId())
                .userId(s.getUser().getId())
                .userExternalId(s.getUser().getExternalUserId())
                .tier(s.getTier())
                .status(s.getStatus())
                .planName(s.getPlan().getName())
                .priceAtSubscription(s.getPriceAtSubscription())
                .startDate(s.getStartDate())
                .endDate(s.getEndDate())
                .daysRemaining(Math.max(0, daysRemaining))
                .autoRenew(s.getAutoRenew())
                .benefits(benefits)
                .build();
    }
}
