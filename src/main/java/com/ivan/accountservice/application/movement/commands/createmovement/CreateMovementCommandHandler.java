package com.ivan.accountservice.application.movement.commands.createmovement;

import com.ivan.accountservice.domain.repository.AccountRepository;
import com.ivan.accountservice.domain.account.valueobjects.AccountId;
import com.ivan.accountservice.domain.movement.Movement;
import com.ivan.accountservice.domain.repository.MovementRepository;
import com.ivan.accountservice.domain.shared.errors.AccountError;
import com.ivan.accountservice.domain.shared.errors.MovementError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class CreateMovementCommandHandler {

    private static final Logger logger = LoggerFactory.getLogger(CreateMovementCommandHandler.class);

    private final MovementRepository movementRepository;
    private final AccountRepository accountRepository;

    public CreateMovementCommandHandler(MovementRepository movementRepository, AccountRepository accountRepository) {
        this.movementRepository = movementRepository;
        this.accountRepository = accountRepository;
    }

    public Movement handle(CreateMovementCommand command) {
        try {
            var accountOptional = accountRepository.findById(AccountId.from(command.accountId()));

            if (accountOptional.isEmpty()) {
                throw new IllegalArgumentException(AccountError.ACCOUNT_NOT_FOUND);
            }

            var account = accountOptional.get();
            BigDecimal newBalance = account.getCurrentBalance().add(command.value());

            if (newBalance.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException(MovementError.INSUFFICIENT_BALANCE);
            }

            account.updateCurrentBalance(newBalance);
            accountRepository.save(account);

            Movement movement = Movement.create(
                    account.getId(),
                    command.date(),
                    command.movementType(),
                    command.value(),
                    newBalance
            );

            Movement savedMovement = movementRepository.save(movement);

            logger.info("Movement created successfully for account {}", command.accountId());

            return savedMovement;
        } catch (IllegalArgumentException ex) {
            logger.error("Validation error creating movement for account {}", command.accountId(), ex);
            throw ex;
        } catch (Exception ex) {
            logger.error("Unexpected error creating movement for account {}", command.accountId(), ex);
            throw new RuntimeException(MovementError.MOVEMENT_UNEXPECTED_ERROR);
        }
    }
}