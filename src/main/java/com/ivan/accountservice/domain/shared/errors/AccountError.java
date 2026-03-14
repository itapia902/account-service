package com.ivan.accountservice.domain.shared.errors;

public final class AccountError {

    private AccountError() {
    }

    public static final String ACCOUNT_ALREADY_EXISTS = "An account with the provided account number already exists.";
    public static final String ACCOUNT_NOT_FOUND = "The account with the provided id does not exist.";
    public static final String ACCOUNT_UNEXPECTED_ERROR = "An unexpected error has occurred. Please contact the administrator.";
}