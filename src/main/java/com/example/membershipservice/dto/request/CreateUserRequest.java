package com.example.membershipservice.dto.request;

import com.example.membershipservice.domain.enums.UserCohort;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateUserRequest {
    @NotBlank(message = "externalUserId is required")
    private String externalUserId;

    @NotBlank(message = "email is required")
    @Email(message = "email must be valid")
    private String email;

    @NotNull(message = "cohort is required")
    private UserCohort cohort;
}
