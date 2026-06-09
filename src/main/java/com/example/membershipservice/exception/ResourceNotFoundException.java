package com.example.membershipservice.exception;

public class ResourceNotFoundException extends MembershipException {
    public ResourceNotFoundException(String message) {
        super(message, "RESOURCE_NOT_FOUND");
    }
}
