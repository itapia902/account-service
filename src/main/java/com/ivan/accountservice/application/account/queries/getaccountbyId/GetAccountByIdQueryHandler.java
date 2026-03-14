package com.ivan.accountservice.application.account.queries.getaccountbyId;

import com.ivan.accountservice.application.account.queries.queryobjects.AccountResult;
import com.ivan.accountservice.domain.repository.AccountRepository;
import com.ivan.accountservice.domain.account.valueobjects.AccountId;
import com.ivan.accountservice.domain.shared.errors.AccountError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class GetAccountByIdQueryHandler {

    private static final Logger logger = LoggerFactory.getLogger(GetAccountByIdQueryHandler.class);

    private final AccountRepository accountRepository;

    public GetAccountByIdQueryHandler(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public AccountResult handle(GetAccountByIdQuery query) {
        try {
            var account = accountRepository.findById(AccountId.from(query.accountId()));

            if (account.isPresent()) {
                var accountData = account.get();

                return new AccountResult(
                        accountData.getId().getValue(),
                        accountData.getClientId(),
                        accountData.getAccountNumber(),
                        accountData.getAccountType(),
                        accountData.getInitialBalance(),
                        accountData.getCurrentBalance(),
                        accountData.getStatus()
                );
            }

            logger.info("Account with id {} not found", query.accountId());
            throw new IllegalArgumentException(AccountError.ACCOUNT_NOT_FOUND);
        } catch (IllegalArgumentException ex) {
            logger.error("Validation error getting account with id {}", query.accountId(), ex);
            throw ex;
        } catch (Exception ex) {
            logger.error("Unexpected error getting account with id {}", query.accountId(), ex);
            throw new RuntimeException(AccountError.ACCOUNT_UNEXPECTED_ERROR);
        }
    }
}