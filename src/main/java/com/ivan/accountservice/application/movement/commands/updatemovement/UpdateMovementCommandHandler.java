package com.ivan.accountservice.application.movement.commands.updatemovement;

import com.ivan.accountservice.domain.repository.AccountRepository;
import com.ivan.accountservice.domain.account.valueobjects.AccountId;
import com.ivan.accountservice.domain.repository.MovementRepository;
import com.ivan.accountservice.domain.movement.valueobjects.MovementId;
import com.ivan.accountservice.domain.shared.errors.AccountError;
import com.ivan.accountservice.domain.shared.errors.MovementError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class UpdateMovementCommandHandler {

    private static final Logger logger = LoggerFactory.getLogger(UpdateMovementCommandHandler.class);

    private final MovementRepository movementRepository;
    private final AccountRepository accountRepository;

    public UpdateMovementCommandHandler(
            MovementRepository movementRepository,
            AccountRepository accountRepository
    ) {
        this.movementRepository = movementRepository;
        this.accountRepository = accountRepository;
    }

    public void handle(UpdateMovementCommand command) {
        try {
            var movementOptional = movementRepository.findById(MovementId.from(command.movementId()));

            if (movementOptional.isEmpty()) {
                throw new IllegalArgumentException(MovementError.MOVEMENT_NOT_FOUND);
            }

            var movementToUpdate = movementOptional.get();

            var accountOptional = accountRepository.findById(AccountId.from(movementToUpdate.getAccountId().getValue()));

            if (accountOptional.isEmpty()) {
                throw new IllegalArgumentException(AccountError.ACCOUNT_NOT_FOUND);
            }

            var account = accountOptional.get();

            BigDecimal currentAccountBalance = account.getCurrentBalance();
            BigDecimal previousMovementValue = movementToUpdate.getValue();
            BigDecimal newMovementValue = command.value();

            BigDecimal newAccountBalance = currentAccountBalance
                    .subtract(previousMovementValue)
                    .add(newMovementValue);

            if (newAccountBalance.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException(MovementError.INSUFFICIENT_BALANCE);
            }

            account.updateCurrentBalance(newAccountBalance);
            accountRepository.save(account);

            movementToUpdate.update(
                    command.date(),
                    command.movementType(),
                    newMovementValue,
                    newAccountBalance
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