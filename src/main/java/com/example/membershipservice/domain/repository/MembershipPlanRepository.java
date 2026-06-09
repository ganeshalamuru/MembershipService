package com.example.membershipservice.domain.repository;

import com.example.membershipservice.domain.entity.MembershipPlan;
import com.example.membershipservice.domain.enums.PlanType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MembershipPlanRepository extends JpaRepository<MembershipPlan, Long> {
    List<MembershipPlan> findByIsActiveTrue();
    List<MembershipPlan> findByPlanTypeAndIsActiveTrue(PlanType planType);
}
