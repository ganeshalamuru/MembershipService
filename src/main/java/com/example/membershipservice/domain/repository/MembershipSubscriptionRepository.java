package com.example.membershipservice.domain.repository;

import com.example.membershipservice.domain.entity.MembershipSubscription;
import com.example.membershipservice.domain.enums.SubscriptionStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MembershipSubscriptionRepository extends JpaRepository<MembershipSubscription, Long> {
    Optional<MembershipSubscription> findByUserIdAndStatus(Long userId, SubscriptionStatus status);
    boolean existsByUserIdAndStatus(Long userId, SubscriptionStatus status);
}
