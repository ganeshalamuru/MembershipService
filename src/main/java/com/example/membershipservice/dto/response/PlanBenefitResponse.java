package com.example.membershipservice.dto.response;

import com.example.membershipservice.domain.entity.PlanBenefit;
import com.example.membershipservice.domain.enums.BenefitType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PlanBenefitResponse {
    private Long id;
    private BenefitType benefitType;
    private String benefitKey;
    private String benefitValue;
    private String description;

    public static PlanBenefitResponse from(PlanBenefit b) {
        return PlanBenefitResponse.builder()
                .id(b.getId())
                .benefitType(b.getBenefitType())
                .benefitKey(b.getBenefitKey())
                .benefitValue(b.getBenefitValue())
                .description(b.getDescription())
                .build();
    }
}
