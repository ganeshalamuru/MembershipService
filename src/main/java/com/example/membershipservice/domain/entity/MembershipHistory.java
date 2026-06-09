package com.example.membershipservice.domain.entity;

import com.example.membershipservice.domain.enums.HistoryEventType;
import com.example.membershipservice.domain.enums.MembershipTier;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "membership_history")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@ToString(exclude = {"subscription", "user"})
public class MembershipHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subscription_id", nullable = false)
    private MembershipSubscription subscription;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private AppUser user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private HistoryEventType eventType;

    @Enumerated(EnumType.STRING)
    private MembershipTier fromTier;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MembershipTier toTier;

    private Long fromPlanId;

    @Column(nullable = false)
    private Long toPlanId;

    private String notes;

    @Column(nullable = false, updatable = false)
    private LocalDateTime occurredAt;

    @PrePersist
    void prePersist() {
        occurredAt = LocalDateTime.now();
    }
}
