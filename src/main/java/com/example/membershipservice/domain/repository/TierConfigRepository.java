package com.example.membershipservice.domain.repository;

import com.example.membershipservice.domain.entity.TierConfig;
import com.example.membershipservice.domain.enums.MembershipTier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TierConfigRepository extends JpaRepository<TierConfig, Long> {
    Optional<TierConfig> findByTier(MembershipTier tier);
}
