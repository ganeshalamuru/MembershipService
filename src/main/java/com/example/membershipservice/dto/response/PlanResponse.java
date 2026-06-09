package com.example.membershipservice.dto.response;

import com.example.membershipservice.domain.entity.MembershipPlan;
import com.example.membershipservice.domain.enums.PlanType;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Data
@Builder
public class PlanResponse {
    private Long id;
    private String name;
    private PlanType planType;
    private BigDecimal price;
    private Integer durationDays;
    private Boolean isActive;
    private String description;
    private List<PlanBenefitResponse> benefits;

    public static PlanResponse from(MembershipPlan plan) {
        List<PlanBenefitResponse> benefits = plan.getBenefits() == null ? List.of() :
                plan.getBenefits().stream()
                        .filter(b -> Boolean.TRUE.equals(b.getIsActive()))
                        .map(PlanBenefitResponse::from)
                        .collect(Collectors.toList());
        return PlanResponse.builder()
                .id(plan.getId())
                .name(plan.getName())
                .planType(plan.getPlanType())
                .price(plan.getPrice())
                .durationDays(plan.getDurationDays())
                .isActive(plan.getIsActive())
                .description(plan.getDescription())
                .benefits(benefits)
                .build();
    }
}
