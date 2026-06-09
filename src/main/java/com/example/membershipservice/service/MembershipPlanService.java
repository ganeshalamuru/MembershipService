package com.example.membershipservice.service;

import com.example.membershipservice.domain.entity.MembershipPlan;
import com.example.membershipservice.domain.entity.PlanBenefit;
import com.example.membershipservice.domain.enums.PlanType;
import com.example.membershipservice.domain.repository.MembershipPlanRepository;
import com.example.membershipservice.domain.repository.PlanBenefitRepository;
import com.example.membershipservice.dto.request.CreatePlanBenefitRequest;
import com.example.membershipservice.dto.request.CreatePlanRequest;
import com.example.membershipservice.dto.request.UpdatePlanRequest;
import com.example.membershipservice.dto.response.PlanBenefitResponse;
import com.example.membershipservice.dto.response.PlanResponse;
import com.example.membershipservice.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class MembershipPlanService {

    private final MembershipPlanRepository planRepository;
    private final PlanBenefitRepository benefitRepository;

    @Transactional(readOnly = true)
    public List<PlanResponse> getActivePlans(PlanType planType) {
        List<MembershipPlan> plans = planType != null
                ? planRepository.findByPlanTypeAndIsActiveTrue(planType)
                : planRepository.findByIsActiveTrue();
        return plans.stream().map(PlanResponse::from).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public PlanResponse getPlan(Long planId) {
        return PlanResponse.from(findById(planId));
    }

    public PlanResponse createPlan(CreatePlanRequest request) {
        MembershipPlan plan = MembershipPlan.builder()
                .name(request.getName())
                .planType(request.getPlanType())
                .price(request.getPrice())
                .durationDays(request.getDurationDays())
                .description(request.getDescription())
                .isActive(true)
                .build();
        return PlanResponse.from(planRepository.save(plan));
    }

    public PlanResponse updatePlan(Long planId, UpdatePlanRequest request) {
        MembershipPlan plan = findById(planId);
        if (request.getName() != null) plan.setName(request.getName());
        if (request.getPrice() != null) plan.setPrice(request.getPrice());
        if (request.getDescription() != null) plan.setDescription(request.getDescription());
        if (request.getIsActive() != null) plan.setIsActive(request.getIsActive());
        return PlanResponse.from(planRepository.save(plan));
    }

    public void deletePlan(Long planId) {
        MembershipPlan plan = findById(planId);
        plan.setIsActive(false);
        planRepository.save(plan);
    }

    public PlanBenefitResponse addBenefit(Long planId, CreatePlanBenefitRequest request) {
        MembershipPlan plan = findById(planId);
        PlanBenefit benefit = PlanBenefit.builder()
                .plan(plan)
                .benefitType(request.getBenefitType())
                .benefitKey(request.getBenefitKey())
                .benefitValue(request.getBenefitValue())
                .description(request.getDescription())
                .isActive(true)
                .build();
        return PlanBenefitResponse.from(benefitRepository.save(benefit));
    }

    public void removeBenefit(Long planId, Long benefitId) {
        PlanBenefit benefit = benefitRepository.findById(benefitId)
                .orElseThrow(() -> new ResourceNotFoundException("Benefit not found: " + benefitId));
        if (!benefit.getPlan().getId().equals(planId)) {
            throw new IllegalArgumentException("Benefit does not belong to plan " + planId);
        }
        benefit.setIsActive(false);
        benefitRepository.save(benefit);
    }

    public MembershipPlan findById(Long planId) {
        return planRepository.findById(planId)
                .orElseThrow(() -> new ResourceNotFoundException("Plan not found: " + planId));
    }
}
