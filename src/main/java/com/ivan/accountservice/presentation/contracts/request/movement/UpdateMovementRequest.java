package com.ivan.accountservice.presentation.contracts.request.movement;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record UpdateMovementRequest(
        UUID movementId,
        LocalDateTime date,
        String movementType,
        BigDecimal value
) {
}