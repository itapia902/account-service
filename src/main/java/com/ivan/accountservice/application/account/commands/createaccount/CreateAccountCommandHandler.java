package com.ivan.accountservice.application.account.commands.createaccount;

import com.ivan.accountservice.domain.account.Account;
import com.ivan.accountservice.domain.repository.AccountRepository;
import com.ivan.accountservice.domain.shared.errors.AccountError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class CreateAccountCommandHandler {

    private static final Logger logger = LoggerFactory.getLogger(CreateAccountCommandHandler.class);

    private final AccountRepository accountRepository;

    public CreateAccountCommandHandler(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account handle(CreateAccountCommand command) {
        try {
            var existingAccount = accountRepository.findByAccountNumber(command.accountNumber());

            if (existingAccount.isPresent()) {
                throw new IllegalArgumentException(AccountError.ACCOUNT_ALREADY_EXISTS);
            }

            Account account = Account.create(
                    command.clientId(),
                    command.accountNumber(),
                    command.accountType(),
                    command.initialBalance(),
                    command.status()
            );

            Account savedAccount = accountRepository.save(account);

            logger.info("Account created successfully with accountNumber {}", command.accountNumber());

            return savedAccount;
        } catch (IllegalArgumentException ex) {
            logger.error("Validation error creating account with accountNumber {}", command.accountNumber(), ex);
            throw ex;
        } catch (Exception ex) {
            logger.error("Unexpected error creating account with accountNumber {}", command.accountNumber(), ex);
            throw new RuntimeException(AccountError.ACCOUNT_UNEXPECTED_ERROR);
        }
    }
}