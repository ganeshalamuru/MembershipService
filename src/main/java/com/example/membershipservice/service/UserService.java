package com.example.membershipservice.service;

import com.example.membershipservice.domain.entity.AppUser;
import com.example.membershipservice.domain.repository.AppUserRepository;
import com.example.membershipservice.dto.request.CreateUserRequest;
import com.example.membershipservice.dto.request.UpdateUserOrdersRequest;
import com.example.membershipservice.dto.response.UserResponse;
import com.example.membershipservice.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    private final AppUserRepository userRepository;

    public UserResponse createUser(CreateUserRequest request) {
        if (userRepository.existsByExternalUserId(request.getExternalUserId())) {
            throw new IllegalArgumentException("User with externalUserId already exists: " + request.getExternalUserId());
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("User with email already exists: " + request.getEmail());
        }
        AppUser user = AppUser.builder()
                .externalUserId(request.getExternalUserId())
                .email(request.getEmail())
                .cohort(request.getCohort())
                .build();
        return UserResponse.from(userRepository.save(user));
    }

    @Transactional(readOnly = true)
    public UserResponse getUser(String externalUserId) {
        return UserResponse.from(findByExternalId(externalUserId));
    }

    public UserResponse updateOrders(String externalUserId, UpdateUserOrdersRequest request) {
        AppUser user = findByExternalId(externalUserId);
        user.setTotalOrderCount(request.getTotalOrderCount());
        user.setCurrentMonthOrderValue(request.getCurrentMonthOrderValue());
        return UserResponse.from(userRepository.save(user));
    }

    public AppUser findByExternalId(String externalUserId) {
        return userRepository.findByExternalUserId(externalUserId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + externalUserId));
    }

    public AppUser findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }
}
