package com.example.membershipservice.domain.entity;

import com.example.membershipservice.domain.enums.BenefitType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "plan_benefit")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@ToString(exclude = "plan")
public class PlanBenefit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "plan_id", nullable = false)
    private MembershipPlan plan;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BenefitType benefitType;

    @Column(nullable = false)
    private String benefitKey;

    @Column(nullable = false)
    private String benefitValue;

    private String description;

    @Column(nullable = false)
    private Boolean isActive;

    @PrePersist
    void prePersist() {
        if (isActive == null) isActive = true;
    }
}
