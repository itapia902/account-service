package com.ivan.accountservice.application.movement.queries.getallmovements;

import com.ivan.accountservice.application.movement.queries.queryobjects.MovementResult;
import com.ivan.accountservice.application.movement.queries.queryobjects.MovementsResult;
import com.ivan.accountservice.domain.repository.MovementRepository;
import com.ivan.accountservice.domain.shared.errors.MovementError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetAllMovementsQueryHandler {

    private static final Logger logger = LoggerFactory.getLogger(GetAllMovementsQueryHandler.class);

    private final MovementRepository movementRepository;

    public GetAllMovementsQueryHandler(MovementRepository movementRepository) {
        this.movementRepository = movementRepository;
    }

    public MovementsResult handle(GetAllMovementsQuery query) {
        try {
            var movements = movementRepository.findAll();

            List<MovementResult> movementResults = movements.stream()
                    .map(movement -> new MovementResult(
                            movement.getId().getValue(),
                            movement.getAccountId().getValue(),
                            movement.getDate(),
                            movement.getMovementType(),
                            movement.getValue(),
                            movement.getBalance()
                    ))
                    .toList();

            return new MovementsResult(movementResults);
        } catch (Exception ex) {
            logger.error("Unexpected error getting all movements", ex);
            throw new RuntimeException(MovementError.MOVEMENT_UNEXPECTED_ERROR);
        }
    }
}