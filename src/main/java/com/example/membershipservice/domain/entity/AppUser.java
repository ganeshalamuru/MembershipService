package com.example.membershipservice.domain.entity;

import com.example.membershipservice.domain.enums.UserCohort;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "app_user")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "external_user_id", nullable = false, unique = true)
    private String externalUserId;

    @Column(nullable = false, unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserCohort cohort;

    @Column(nullable = false)
    private Integer totalOrderCount;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal currentMonthOrderValue;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    void prePersist() {
        createdAt = LocalDateTime.now();
        if (cohort == null) cohort = UserCohort.REGULAR;
        if (totalOrderCount == null) totalOrderCount = 0;
        if (currentMonthOrderValue == null) currentMonthOrderValue = BigDecimal.ZERO;
    }
}
