package com.ivan.accountservice.application.movement.queries.getmovementsbydaterange;

import java.time.LocalDateTime;
import java.util.UUID;

public record GetMovementsByAccountIdAndDateBetweenQuery(
        UUID accountId,
        LocalDateTime startDate,
        LocalDateTime endDate
) {
}