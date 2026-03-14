package com.ivan.accountservice.application.movement.commands.updatemovement;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;


public record UpdateMovementCommand(
        UUID movementId,
        LocalDateTime date,
        String movementType,
        BigDecimal value
) {
}