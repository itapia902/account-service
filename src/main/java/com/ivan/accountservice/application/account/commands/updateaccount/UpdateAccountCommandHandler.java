package com.ivan.accountservice.application.account.commands.updateaccount;


import com.ivan.accountservice.domain.repository.AccountRepository;
import com.ivan.accountservice.domain.account.valueobjects.AccountId;
import com.ivan.accountservice.domain.shared.errors.AccountError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class UpdateAccountCommandHandler {

    private static final Logger logger = LoggerFactory.getLogger(UpdateAccountCommandHandler.class);

    private final AccountRepository accountRepository;

    public UpdateAccountCommandHandler(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public void handle(UpdateAccountCommand command) {
        try {
            var account = accountRepository.findById(AccountId.from(command.accountId()));

            if (account.isEmpty()) {
                throw new IllegalArgumentException(AccountError.ACCOUNT_NOT_FOUND);
            }

            var accountToUpdate = account.get();

            accountToUpdate.update(
                    command.accountNumber(),
                    command.accountType(),
                    command.initialBalance(),
                    command.status()
            );

            accountRepository.save(accountToUpdate);

            logger.info("Account updated successfully with accountId {}", command.accountId());
        } catch (IllegalArgumentException ex) {
            logger.error("Validation error updating account with accountId {}", command.accountId(), ex);
            throw ex;
        } catch (Exception ex) {
            logger.error("Unexpected error updating account with accountId {}", command.accountId(), ex);
            throw new RuntimeException(AccountError.ACCOUNT_UNEXPECTED_ERROR);
        }
    }
}