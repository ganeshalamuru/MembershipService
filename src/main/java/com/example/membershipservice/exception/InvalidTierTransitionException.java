package com.example.membershipservice.exception;

public class InvalidTierTransitionException extends MembershipException {
    public InvalidTierTransitionException(String message) {
        super(message, "INVALID_TIER_TRANSITION");
    }
}
