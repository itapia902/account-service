package com.ivan.accountservice.domain.shared.errors;

public final class MovementError {

    private MovementError() {
    }

    public static final String MOVEMENT_NOT_FOUND = "El movimiento con el ID proporcionado no existe.";
    public static final String MOVEMENT_UNEXPECTED_ERROR = "Se ha producido un error inesperado. Póngase en contacto con el administrador.";
    public static final String INSUFFICIENT_BALANCE = "Saldo no disponible";
}