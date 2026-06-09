package com.example.membershipservice.exception;

public class MembershipException extends RuntimeException {
    private final String errorCode;

    public MembershipException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}
