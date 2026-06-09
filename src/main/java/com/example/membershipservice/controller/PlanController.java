package com.example.membershipservice.controller;

import com.example.membershipservice.domain.enums.PlanType;
import com.example.membershipservice.dto.response.ApiResponse;
import com.example.membershipservice.dto.response.PlanResponse;
import com.example.membershipservice.service.MembershipPlanService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Plans")
@RestController
@RequestMapping("/api/v1/plans")
@RequiredArgsConstructor
public class PlanController {

    private final MembershipPlanService planService;

    @GetMapping
    public ApiResponse<List<PlanResponse>> getPlans(
            @RequestParam(required = false) PlanType type) {
        return ApiResponse.success(planService.getActivePlans(type));
    }

    @GetMapping("/{planId}")
    public ApiResponse<PlanResponse> getPlan(@PathVariable Long planId) {
        return ApiResponse.success(planService.getPlan(planId));
    }
}
