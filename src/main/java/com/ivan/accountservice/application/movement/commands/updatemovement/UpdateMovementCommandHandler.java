package com.ivan.accountservice.application.movement.commands.updatemovement;

import com.ivan.accountservice.domain.repository.MovementRepository;
import com.ivan.accountservice.domain.movement.valueobjects.MovementId;
import com.ivan.accountservice.domain.shared.errors.MovementError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class UpdateMovementCommandHandler {

    private static final Logger logger = LoggerFactory.getLogger(UpdateMovementCommandHandler.class);

    private final MovementRepository movementRepository;

    public UpdateMovementCommandHandler(MovementRepository movementRepository) {
        this.movementRepository = movementRepository;
    }

    public void handle(UpdateMovementCommand command) {
        try {
            var movement = movementRepository.findById(MovementId.from(command.movementId()));

            if (movement.isEmpty()) {
                throw new IllegalArgumentException(MovementError.MOVEMENT_NOT_FOUND);
            }

            var movementToUpdate = movement.get();

            movementToUpdate.update(
                    command.date(),
                    command.movementType(),
                    command.value(),
                    movementToUpdate.getBalance()
            );

            movementRepository.save(movementToUpdate);

            logger.info("Movement updated successfully with movementId {}", command.movementId());
        } catch (IllegalArgumentException ex) {
            logger.error("Validation error updating movement with movementId {}", command.movementId(), ex);
            throw ex;
        } catch (Exception ex) {
            logger.error("Unexpected error updating movement with movementId {}", command.movementId(), ex);
            throw new RuntimeException(MovementError.MOVEMENT_UNEXPECTED_ERROR);
        }
    }
}