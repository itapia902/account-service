package com.ivan.accountservice.application.movement.commands.createmovement;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record CreateMovementCommand(
        UUID accountId,
        LocalDateTime date,
        String movementType,
        BigDecimal value
) {
}