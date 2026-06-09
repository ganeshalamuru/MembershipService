package com.example.membershipservice.dto.response;

import com.example.membershipservice.domain.entity.AppUser;
import com.example.membershipservice.domain.enums.UserCohort;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class UserResponse {
    private Long id;
    private String externalUserId;
    private String email;
    private UserCohort cohort;
    private Integer totalOrderCount;
    private BigDecimal currentMonthOrderValue;
    private LocalDateTime createdAt;

    public static UserResponse from(AppUser user) {
        return UserResponse.builder()
                .id(user.getId())
                .externalUserId(user.getExternalUserId())
                .email(user.getEmail())
                .cohort(user.getCohort())
                .totalOrderCount(user.getTotalOrderCount())
                .currentMonthOrderValue(user.getCurrentMonthOrderValue())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
