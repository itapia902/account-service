package com.ivan.accountservice.domain.shared.errors;

public final class MovementError {

    private MovementError() {
    }

    public static final String MOVEMENT_NOT_FOUND = "The movement with the provided id does not exist.";
    public static final String MOVEMENT_UNEXPECTED_ERROR = "An unexpected error has occurred. Please contact the administrator.";
    public static final String INSUFFICIENT_BALANCE = "Balance Not Available";
}