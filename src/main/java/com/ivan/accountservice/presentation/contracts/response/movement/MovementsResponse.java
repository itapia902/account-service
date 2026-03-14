package com.ivan.accountservice.presentation.contracts.response.movement;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import java.util.List;

public record MovementsResponse(List<MovementResponse> movements) {
}