package com.example.membershipservice.controller;

import com.example.membershipservice.dto.request.CreatePlanBenefitRequest;
import com.example.membershipservice.dto.request.CreatePlanRequest;
import com.example.membershipservice.dto.request.UpdatePlanRequest;
import com.example.membershipservice.dto.response.ApiResponse;
import com.example.membershipservice.dto.response.PlanBenefitResponse;
import com.example.membershipservice.dto.response.PlanResponse;
import com.example.membershipservice.service.MembershipPlanService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Admin - Plans")
@RestController
@RequestMapping("/api/v1/admin/plans")
@RequiredArgsConstructor
public class AdminPlanController {

    private final MembershipPlanService planService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<PlanResponse> createPlan(@Valid @RequestBody CreatePlanRequest request) {
        return ApiResponse.success(planService.createPlan(request));
    }

    @PutMapping("/{planId}")
    public ApiResponse<PlanResponse> updatePlan(
            @PathVariable Long planId,
            @Valid @RequestBody UpdatePlanRequest request) {
        return ApiResponse.success(planService.updatePlan(planId, request));
    }

    @DeleteMapping("/{planId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePlan(@PathVariable Long planId) {
        planService.deletePlan(planId);
    }

    @PostMapping("/{planId}/benefits")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<PlanBenefitResponse> addBenefit(
            @PathVariable Long planId,
            @Valid @RequestBody CreatePlanBenefitRequest request) {
        return ApiResponse.success(planService.addBenefit(planId, request));
    }

    @DeleteMapping("/{planId}/benefits/{benefitId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeBenefit(@PathVariable Long planId, @PathVariable Long benefitId) {
        planService.removeBenefit(planId, benefitId);
    }
}
