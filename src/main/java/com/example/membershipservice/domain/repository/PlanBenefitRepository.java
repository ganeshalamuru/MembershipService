package com.example.membershipservice.domain.repository;

import com.example.membershipservice.domain.entity.PlanBenefit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlanBenefitRepository extends JpaRepository<PlanBenefit, Long> {
    List<PlanBenefit> findByPlanIdAndIsActiveTrue(Long planId);
}
