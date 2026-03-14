package com.ivan.accountservice.application.movement.commands.deletemovement;

import java.util.UUID;

public record DeleteMovementCommand(UUID movementId) {
}