package com.ivan.accountservice.presentation.contracts.request.movement;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record CreateMovementRequest(
        UUID accountId,
        LocalDateTime date,
        String movementType,
        BigDecimal value
) {
}