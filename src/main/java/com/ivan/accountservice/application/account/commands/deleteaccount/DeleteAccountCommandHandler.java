package com.ivan.accountservice.application.account.commands.deleteaccount;

import com.ivan.accountservice.domain.repository.AccountRepository;
import com.ivan.accountservice.domain.account.valueobjects.AccountId;
import com.ivan.accountservice.domain.shared.errors.AccountError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DeleteAccountCommandHandler {

    private static final Logger logger = LoggerFactory.getLogger(DeleteAccountCommandHandler.class);

    private final AccountRepository accountRepository;

    public DeleteAccountCommandHandler(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public void handle(DeleteAccountCommand command) {
        try {
            var account = accountRepository.findById(AccountId.from(command.accountId()));

            if (account.isEmpty()) {
                throw new IllegalArgumentException(AccountError.ACCOUNT_NOT_FOUND);
            }

            accountRepository.deleteById(account.get().getId());

            logger.info("Account deleted successfully with accountId {}", command.accountId());
        } catch (IllegalArgumentException ex) {
            logger.error("Validation error deleting account with accountId {}", command.accountId(), ex);
            throw ex;
        } catch (Exception ex) {
            logger.error("Unexpected error deleting account with accountId {}", command.accountId(), ex);
            throw new RuntimeException(AccountError.ACCOUNT_UNEXPECTED_ERROR);
        }
    }
}