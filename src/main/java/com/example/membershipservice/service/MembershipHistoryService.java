package com.example.membershipservice.service;

import com.example.membershipservice.domain.entity.AppUser;
import com.example.membershipservice.domain.entity.MembershipHistory;
import com.example.membershipservice.domain.entity.MembershipSubscription;
import com.example.membershipservice.domain.enums.HistoryEventType;
import com.example.membershipservice.domain.enums.MembershipTier;
import com.example.membershipservice.domain.repository.MembershipHistoryRepository;
import com.example.membershipservice.dto.response.MembershipHistoryResponse;
import com.example.membershipservice.dto.response.PagedResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class MembershipHistoryService {

    private final MembershipHistoryRepository historyRepository;

    public void record(MembershipSubscription subscription, AppUser user,
                       HistoryEventType eventType, MembershipTier fromTier, MembershipTier toTier,
                       Long fromPlanId, Long toPlanId, String notes) {
        MembershipHistory history = MembershipHistory.builder()
                .subscription(subscription)
                .user(user)
                .eventType(eventType)
                .fromTier(fromTier)
                .toTier(toTier)
                .fromPlanId(fromPlanId)
                .toPlanId(toPlanId)
                .notes(notes)
                .build();
        historyRepository.save(history);
    }

    @Transactional(readOnly = true)
    public PagedResponse<MembershipHistoryResponse> getUserHistory(Long userId, int page, int size) {
        return PagedResponse.from(
                historyRepository.findByUserIdOrderByOccurredAtDesc(userId, PageRequest.of(page, size)),
                MembershipHistoryResponse::from
        );
    }
}
