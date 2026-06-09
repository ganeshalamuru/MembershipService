package com.example.membershipservice.controller;

import com.example.membershipservice.dto.request.CreateUserRequest;
import com.example.membershipservice.dto.request.UpdateUserOrdersRequest;
import com.example.membershipservice.dto.response.ApiResponse;
import com.example.membershipservice.dto.response.UserResponse;
import com.example.membershipservice.service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Users")
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<UserResponse> createUser(@Valid @RequestBody CreateUserRequest request) {
        return ApiResponse.success(userService.createUser(request));
    }

    @GetMapping("/{externalUserId}")
    public ApiResponse<UserResponse> getUser(@PathVariable String externalUserId) {
        return ApiResponse.success(userService.getUser(externalUserId));
    }

    @PatchMapping("/{externalUserId}/orders")
    public ApiResponse<UserResponse> updateOrders(
            @PathVariable String externalUserId,
            @Valid @RequestBody UpdateUserOrdersRequest request) {
        return ApiResponse.success(userService.updateOrders(externalUserId, request));
    }
}
