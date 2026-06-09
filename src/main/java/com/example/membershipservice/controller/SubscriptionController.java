package com.example.membershipservice.controller;

import com.example.membershipservice.dto.request.CancelSubscriptionRequest;
import com.example.membershipservice.dto.request.ChangeTierRequest;
import com.example.membershipservice.dto.request.SubscribeRequest;
import com.example.membershipservice.dto.response.*;
import com.example.membershipservice.service.SubscriptionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Subscriptions")
@RestController
@RequestMapping("/api/v1/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<SubscriptionResponse> subscribe(@Valid @RequestBody SubscribeRequest request) {
        return ApiResponse.success(subscriptionService.subscribe(request));
    }

    @GetMapping("/users/{externalUserId}/current")
    public ApiResponse<CurrentMembershipResponse> getCurrentMembership(@PathVariable String externalUserId) {
        return ApiResponse.success(subscriptionService.getCurrentMembership(externalUserId));
    }

    @GetMapping("/users/{externalUserId}/history")
    public ApiResponse<PagedResponse<MembershipHistoryResponse>> getHistory(
            @PathVariable String externalUserId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.success(subscriptionService.getUserHistory(externalUserId, page, size));
    }

    @PatchMapping("/{subscriptionId}/upgrade")
    public ApiResponse<SubscriptionResponse> upgrade(
            @PathVariable Long subscriptionId,
            @Valid @RequestBody ChangeTierRequest request) {
        return ApiResponse.success(subscriptionService.upgradeTier(subscriptionId, request));
    }

    @PatchMapping("/{subscriptionId}/downgrade")
    public ApiResponse<SubscriptionResponse> downgrade(
            @PathVariable Long subscriptionId,
            @Valid @RequestBody ChangeTierRequest request) {
        return ApiResponse.success(subscriptionService.downgradeTier(subscriptionId, request));
    }

    @DeleteMapping("/{subscriptionId}")
    public ApiResponse<SubscriptionResponse> cancel(
            @PathVariable Long subscriptionId,
            @RequestBody(required = false) CancelSubscriptionRequest request) {
        return ApiResponse.success(subscriptionService.cancelSubscription(subscriptionId, request));
    }
}
