package com.ivan.accountservice.presentation.contracts.response.movement;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record MovementResponse(
        UUID movementId,
        UUID accountId,
        LocalDateTime date,
        String movementType,
        BigDecimal value,
        BigDecimal balance
) {
}