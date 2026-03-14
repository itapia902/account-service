package com.ivan.accountservice.application.movement.queries.getmovementbyid;

import com.ivan.accountservice.application.movement.queries.queryobjects.MovementResult;
import com.ivan.accountservice.domain.repository.MovementRepository;
import com.ivan.accountservice.domain.movement.valueobjects.MovementId;
import com.ivan.accountservice.domain.shared.errors.MovementError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class GetMovementByIdQueryHandler {

    private static final Logger logger = LoggerFactory.getLogger(GetMovementByIdQueryHandler.class);

    private final MovementRepository movementRepository;

    public GetMovementByIdQueryHandler(MovementRepository movementRepository) {
        this.movementRepository = movementRepository;
    }

    public MovementResult handle(GetMovementByIdQuery query) {
        try {
            var movement = movementRepository.findById(MovementId.from(query.movementId()));

            if (movement.isPresent()) {
                var movementData = movement.get();

                return new MovementResult(
                        movementData.getId().getValue(),
                        movementData.getAccountId().getValue(),
                        movementData.getDate(),
                        movementData.getMovementType(),
                        movementData.getValue(),
                        movementData.getBalance()
                );
            }

            logger.info("Movement with id {} not found", query.movementId());
            throw new IllegalArgumentException(MovementError.MOVEMENT_NOT_FOUND);
        } catch (IllegalArgumentException ex) {
            logger.error("Validation error getting movement with id {}", query.movementId(), ex);
            throw ex;
        } catch (Exception ex) {
            logger.error("Unexpected error getting movement with id {}", query.movementId(), ex);
            throw new RuntimeException(MovementError.MOVEMENT_UNEXPECTED_ERROR);
        }
    }
}