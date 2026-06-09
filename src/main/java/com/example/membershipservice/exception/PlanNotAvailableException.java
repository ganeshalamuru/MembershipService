package com.example.membershipservice.exception;

public class PlanNotAvailableException extends MembershipException {
    public PlanNotAvailableException(String message) {
        super(message, "PLAN_NOT_AVAILABLE");
    }
}
