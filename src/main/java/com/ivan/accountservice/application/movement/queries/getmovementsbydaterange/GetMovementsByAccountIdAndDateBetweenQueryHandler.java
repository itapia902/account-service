package com.ivan.accountservice.application.movement.queries.getmovementsbydaterange;


import com.ivan.accountservice.application.movement.queries.queryobjects.MovementResult;
import com.ivan.accountservice.application.movement.queries.queryobjects.MovementsResult;
import com.ivan.accountservice.domain.account.valueobjects.AccountId;
import com.ivan.accountservice.domain.repository.MovementRepository;
import com.ivan.accountservice.domain.shared.errors.MovementError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetMovementsByAccountIdAndDateBetweenQueryHandler {

    private static final Logger logger = LoggerFactory.getLogger(GetMovementsByAccountIdAndDateBetweenQueryHandler.class);

    private final MovementRepository movementRepository;

    public GetMovementsByAccountIdAndDateBetweenQueryHandler(MovementRepository movementRepository) {
        this.movementRepository = movementRepository;
    }

    public MovementsResult handle(GetMovementsByAccountIdAndDateBetweenQuery query) {
        try {
            var movements = movementRepository.findByAccountIdAndDateBetween(
                    AccountId.from(query.accountId()),
                    query.startDate(),
                    query.endDate()
            );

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
            logger.error("Unexpected error getting movements by date range for accountId {}", query.accountId(), ex);
            throw new RuntimeException(MovementError.MOVEMENT_UNEXPECTED_ERROR);
        }
    }
}