package com.example.membershipservice.service;

import com.example.membershipservice.domain.entity.AppUser;
import com.example.membershipservice.domain.entity.MembershipPlan;
import com.example.membershipservice.domain.entity.MembershipSubscription;
import com.example.membershipservice.domain.enums.HistoryEventType;
import com.example.membershipservice.domain.enums.MembershipTier;
import com.example.membershipservice.domain.enums.SubscriptionStatus;
import com.example.membershipservice.domain.repository.MembershipSubscriptionRepository;
import com.example.membershipservice.dto.request.CancelSubscriptionRequest;
import com.example.membershipservice.dto.request.ChangeTierRequest;
import com.example.membershipservice.dto.request.SubscribeRequest;
import com.example.membershipservice.dto.response.CurrentMembershipResponse;
import com.example.membershipservice.dto.response.MembershipHistoryResponse;
import com.example.membershipservice.dto.response.PagedResponse;
import com.example.membershipservice.dto.response.SubscriptionResponse;
import com.example.membershipservice.exception.DuplicateSubscriptionException;
import com.example.membershipservice.exception.InvalidTierTransitionException;
import com.example.membershipservice.exception.PlanNotAvailableException;
import com.example.membershipservice.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class SubscriptionService {

    private final MembershipSubscriptionRepository subscriptionRepository;
    private final UserService userService;
    private final MembershipPlanService planService;
    private final MembershipHistoryService historyService;

    public SubscriptionResponse subscribe(SubscribeRequest request) {
        AppUser user = userService.findByExternalId(request.getExternalUserId());

        if (subscriptionRepository.existsByUserIdAndStatus(user.getId(), SubscriptionStatus.ACTIVE)) {
            throw new DuplicateSubscriptionException(
                    "User already has an active subscription. Cancel it before subscribing to a new plan.");
        }

        MembershipPlan plan = planService.findById(request.getPlanId());
        if (!Boolean.TRUE.equals(plan.getIsActive())) {
            throw new PlanNotAvailableException("Plan is not available: " + plan.getName());
        }

        LocalDate startDate = LocalDate.now();
        MembershipSubscription subscription = MembershipSubscription.builder()
                .user(user)
                .plan(plan)
                .tier(request.getTier())
                .status(SubscriptionStatus.ACTIVE)
                .startDate(startDate)
                .endDate(startDate.plusDays(plan.getDurationDays()))
                .autoRenew(Boolean.TRUE.equals(request.getAutoRenew()))
                .priceAtSubscription(plan.getPrice())
                .build();

        subscription = subscriptionRepository.save(subscription);

        historyService.record(subscription, user,
                HistoryEventType.SUBSCRIBED, null, request.getTier(),
                null, plan.getId(), null);

        return SubscriptionResponse.from(subscription);
    }

    @Transactional(readOnly = true)
    public CurrentMembershipResponse getCurrentMembership(String externalUserId) {
        AppUser user = userService.findByExternalId(externalUserId);
        MembershipSubscription subscription = subscriptionRepository
                .findByUserIdAndStatus(user.getId(), SubscriptionStatus.ACTIVE)
                .orElseThrow(() -> new ResourceNotFoundException("No active subscription found for user: " + externalUserId));
        return CurrentMembershipResponse.from(subscription);
    }

    @Transactional(readOnly = true)
    public PagedResponse<MembershipHistoryResponse> getUserHistory(String externalUserId, int page, int size) {
        AppUser user = userService.findByExternalId(externalUserId);
        return historyService.getUserHistory(user.getId(), page, size);
    }

    public SubscriptionResponse upgradeTier(Long subscriptionId, ChangeTierRequest request) {
        MembershipSubscription subscription = findActiveById(subscriptionId);
        MembershipTier currentTier = subscription.getTier();
        MembershipTier targetTier = request.getTargetTier();

        if (targetTier.ordinal() <= currentTier.ordinal()) {
            throw new InvalidTierTransitionException(
                    "Upgrade requires a higher tier. Current: " + currentTier + ", requested: " + targetTier);
        }

        subscription.setPreviousTier(currentTier);
        subscription.setTier(targetTier);
        subscription.setTierChangedAt(LocalDateTime.now());
        subscription = subscriptionRepository.save(subscription);

        historyService.record(subscription, subscription.getUser(),
                HistoryEventType.UPGRADED, currentTier, targetTier,
                subscription.getPlan().getId(), subscription.getPlan().getId(), null);

        return SubscriptionResponse.from(subscription);
    }

    public SubscriptionResponse downgradeTier(Long subscriptionId, ChangeTierRequest request) {
        MembershipSubscription subscription = findActiveById(subscriptionId);
        MembershipTier currentTier = subscription.getTier();
        MembershipTier targetTier = request.getTargetTier();

        if (targetTier.ordinal() >= currentTier.ordinal()) {
            throw new InvalidTierTransitionException(
                    "Downgrade requires a lower tier. Current: " + currentTier + ", requested: " + targetTier);
        }

        subscription.setPreviousTier(currentTier);
        subscription.setTier(targetTier);
        subscription.setTierChangedAt(LocalDateTime.now());
        subscription = subscriptionRepository.save(subscription);

        historyService.record(subscription, subscription.getUser(),
                HistoryEventType.DOWNGRADED, currentTier, targetTier,
                subscription.getPlan().getId(), subscription.getPlan().getId(), null);

        return SubscriptionResponse.from(subscription);
    }

    public SubscriptionResponse cancelSubscription(Long subscriptionId, CancelSubscriptionRequest request) {
        MembershipSubscription subscription = subscriptionRepository.findById(subscriptionId)
                .orElseThrow(() -> new ResourceNotFoundException("Subscription not found: " + subscriptionId));

        if (subscription.getStatus() != SubscriptionStatus.ACTIVE) {
            throw new IllegalArgumentException(
                    "Cannot cancel a subscription with status: " + subscription.getStatus());
        }

        MembershipTier tier = subscription.getTier();
        subscription.setStatus(SubscriptionStatus.CANCELLED);
        subscription.setCancelledAt(LocalDateTime.now());
        subscription.setCancellationReason(request != null ? request.getReason() : null);
        subscription = subscriptionRepository.save(subscription);

        historyService.record(subscription, subscription.getUser(),
                HistoryEventType.CANCELLED, tier, tier,
                subscription.getPlan().getId(), subscription.getPlan().getId(),
                request != null ? request.getReason() : null);

        return SubscriptionResponse.from(subscription);
    }

    private MembershipSubscription findActiveById(Long subscriptionId) {
        MembershipSubscription subscription = subscriptionRepository.findById(subscriptionId)
                .orElseThrow(() -> new ResourceNotFoundException("Subscription not found: " + subscriptionId));
        if (subscription.getStatus() != SubscriptionStatus.ACTIVE) {
            throw new IllegalArgumentException("Subscription is not active: " + subscription.getStatus());
        }
        return subscription;
    }
}
