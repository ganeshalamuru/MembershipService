package com.example.membershipservice.service;

import com.example.membershipservice.domain.entity.TierConfig;
import com.example.membershipservice.domain.enums.MembershipTier;
import com.example.membershipservice.domain.repository.TierConfigRepository;
import com.example.membershipservice.dto.request.UpdateTierConfigRequest;
import com.example.membershipservice.dto.response.TierConfigResponse;
import com.example.membershipservice.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class TierConfigService {

    private final TierConfigRepository tierConfigRepository;

    @Transactional(readOnly = true)
    public List<TierConfigResponse> getAllTiers() {
        return tierConfigRepository.findAll().stream()
                .map(TierConfigResponse::from)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public TierConfigResponse getTier(MembershipTier tier) {
        return TierConfigResponse.from(findByTier(tier));
    }

    public TierConfigResponse updateTierConfig(MembershipTier tier, UpdateTierConfigRequest request) {
        TierConfig config = findByTier(tier);
        config.setMinOrderCount(request.getMinOrderCount());
        config.setMinMonthlyOrderValue(request.getMinMonthlyOrderValue());
        config.setEligibleCohorts(request.getEligibleCohorts());
        config.setDisplayName(request.getDisplayName());
        config.setDisplayDescription(request.getDisplayDescription());
        return TierConfigResponse.from(tierConfigRepository.save(config));
    }

    public TierConfig findByTier(MembershipTier tier) {
        return tierConfigRepository.findByTier(tier)
                .orElseThrow(() -> new ResourceNotFoundException("TierConfig not found for tier: " + tier));
    }
}
