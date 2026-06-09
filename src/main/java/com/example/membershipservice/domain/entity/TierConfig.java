package com.example.membershipservice.domain.entity;

import com.example.membershipservice.domain.enums.MembershipTier;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "tier_config")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class TierConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true)
    private MembershipTier tier;

    @Column(nullable = false)
    private Integer minOrderCount;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal minMonthlyOrderValue;

    // Comma-separated cohort names, null means all cohorts are eligible
    @Column(name = "eligible_cohorts")
    private String eligibleCohorts;

    @Column(nullable = false)
    private String displayName;

    private String displayDescription;

    @Column(nullable = false)
    private Integer sortOrder;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    @PreUpdate
    void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
