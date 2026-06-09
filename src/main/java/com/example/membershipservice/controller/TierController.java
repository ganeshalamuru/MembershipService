package com.example.membershipservice.controller;

import com.example.membershipservice.domain.enums.MembershipTier;
import com.example.membershipservice.dto.response.ApiResponse;
import com.example.membershipservice.dto.response.TierConfigResponse;
import com.example.membershipservice.service.TierConfigService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Tiers")
@RestController
@RequestMapping("/api/v1/tiers")
@RequiredArgsConstructor
public class TierController {

    private final TierConfigService tierConfigService;

    @GetMapping
    public ApiResponse<List<TierConfigResponse>> getAllTiers() {
        return ApiResponse.success(tierConfigService.getAllTiers());
    }

    @GetMapping("/{tier}")
    public ApiResponse<TierConfigResponse> getTier(@PathVariable MembershipTier tier) {
        return ApiResponse.success(tierConfigService.getTier(tier));
    }
}
