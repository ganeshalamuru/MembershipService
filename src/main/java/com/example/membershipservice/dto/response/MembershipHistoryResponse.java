package com.example.membershipservice.dto.response;

import com.example.membershipservice.domain.entity.MembershipHistory;
import com.example.membershipservice.domain.enums.HistoryEventType;
import com.example.membershipservice.domain.enums.MembershipTier;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class MembershipHistoryResponse {
    private Long historyId;
    private Long subscriptionId;
    private HistoryEventType eventType;
    private MembershipTier fromTier;
    private MembershipTier toTier;
    private Long fromPlanId;
    private Long toPlanId;
    private String notes;
    private LocalDateTime occurredAt;

    public static MembershipHistoryResponse from(MembershipHistory h) {
        return MembershipHistoryResponse.builder()
                .historyId(h.getId())
                .subscriptionId(h.getSubscription().getId())
                .eventType(h.getEventType())
                .fromTier(h.getFromTier())
                .toTier(h.getToTier())
                .fromPlanId(h.getFromPlanId())
                .toPlanId(h.getToPlanId())
                .notes(h.getNotes())
                .occurredAt(h.getOccurredAt())
                .build();
    }
}
