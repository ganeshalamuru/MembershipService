package com.example.membershipservice.domain.repository;

import com.example.membershipservice.domain.entity.MembershipHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembershipHistoryRepository extends JpaRepository<MembershipHistory, Long> {
    Page<MembershipHistory> findByUserIdOrderByOccurredAtDesc(Long userId, Pageable pageable);
}
