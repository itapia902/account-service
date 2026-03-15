package com.ivan.accountservice.domain.shared.errors;

public final class AccountError {

    private AccountError() {
    }

    public static final String ACCOUNT_ALREADY_EXISTS = "Ya existe una cuenta con el número proporcionado.";
    public static final String ACCOUNT_NOT_FOUND = "La cuenta con el id proporcionado no existe.";
    public static final String ACCOUNT_UNEXPECTED_ERROR = "Se ha producido un error inesperado. Póngase en contacto con el administrador.";
}