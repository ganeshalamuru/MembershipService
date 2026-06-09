package com.example.membershipservice.dto.response;

import com.example.membershipservice.domain.entity.TierConfig;
import com.example.membershipservice.domain.enums.MembershipTier;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Data
@Builder
public class TierConfigResponse {
    private Long id;
    private MembershipTier tier;
    private String displayName;
    private String displayDescription;
    private Integer minOrderCount;
    private BigDecimal minMonthlyOrderValue;
    private List<String> eligibleCohorts;
    private Integer sortOrder;

    public static TierConfigResponse from(TierConfig tc) {
        List<String> cohorts = tc.getEligibleCohorts() == null || tc.getEligibleCohorts().isBlank()
                ? List.of()
                : Arrays.asList(tc.getEligibleCohorts().split(","));
        return TierConfigResponse.builder()
                .id(tc.getId())
                .tier(tc.getTier())
                .displayName(tc.getDisplayName())
                .displayDescription(tc.getDisplayDescription())
                .minOrderCount(tc.getMinOrderCount())
                .minMonthlyOrderValue(tc.getMinMonthlyOrderValue())
                .eligibleCohorts(cohorts)
                .sortOrder(tc.getSortOrder())
                .build();
    }
}
