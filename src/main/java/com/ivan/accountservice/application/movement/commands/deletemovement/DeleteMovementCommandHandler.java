package com.ivan.accountservice.application.movement.commands.deletemovement;

import com.ivan.accountservice.domain.repository.MovementRepository;
import com.ivan.accountservice.domain.movement.valueobjects.MovementId;
import com.ivan.accountservice.domain.shared.errors.MovementError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DeleteMovementCommandHandler {

    private static final Logger logger = LoggerFactory.getLogger(DeleteMovementCommandHandler.class);

    private final MovementRepository movementRepository;

    public DeleteMovementCommandHandler(MovementRepository movementRepository) {
        this.movementRepository = movementRepository;
    }

    public void handle(DeleteMovementCommand command) {
        try {
            var movement = movementRepository.findById(MovementId.from(command.movementId()));

            if (movement.isEmpty()) {
                throw new IllegalArgumentException(MovementError.MOVEMENT_NOT_FOUND);
            }

            movementRepository.deleteById(movement.get().getId());

            logger.info("Movement deleted successfully with movementId {}", command.movementId());
        } catch (IllegalArgumentException ex) {
            logger.error("Validation error deleting movement with movementId {}", command.movementId(), ex);
            throw ex;
        } catch (Exception ex) {
            logger.error("Unexpected error deleting movement with movementId {}", command.movementId(), ex);
            throw new RuntimeException(MovementError.MOVEMENT_UNEXPECTED_ERROR);
        }
    }
}