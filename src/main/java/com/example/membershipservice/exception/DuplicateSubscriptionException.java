package com.example.membershipservice.exception;

public class DuplicateSubscriptionException extends MembershipException {
    public DuplicateSubscriptionException(String message) {
        super(message, "DUPLICATE_SUBSCRIPTION");
    }
}
