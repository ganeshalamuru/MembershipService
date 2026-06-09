package com.example.membershipservice.controller;

import com.example.membershipservice.domain.enums.MembershipTier;
import com.example.membershipservice.dto.request.UpdateTierConfigRequest;
import com.example.membershipservice.dto.response.ApiResponse;
import com.example.membershipservice.dto.response.TierConfigResponse;
import com.example.membershipservice.service.TierConfigService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Admin - Tiers")
@RestController
@RequestMapping("/api/v1/admin/tiers")
@RequiredArgsConstructor
public class AdminTierController {

    private final TierConfigService tierConfigService;

    @GetMapping
    public ApiResponse<List<TierConfigResponse>> getAllTiers() {
        return ApiResponse.success(tierConfigService.getAllTiers());
    }

    @PutMapping("/{tier}")
    public ApiResponse<TierConfigResponse> updateTierConfig(
            @PathVariable MembershipTier tier,
            @Valid @RequestBody UpdateTierConfigRequest request) {
        return ApiResponse.success(tierConfigService.updateTierConfig(tier, request));
    }
}
