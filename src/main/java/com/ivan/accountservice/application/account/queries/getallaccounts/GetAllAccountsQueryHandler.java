package com.ivan.accountservice.application.account.queries.getallaccounts;

import com.ivan.accountservice.application.account.queries.queryobjects.AccountResult;
import com.ivan.accountservice.application.account.queries.queryobjects.AccountsResult;
import com.ivan.accountservice.domain.repository.AccountRepository;
import com.ivan.accountservice.domain.shared.errors.AccountError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GetAllAccountsQueryHandler {

    private static final Logger logger = LoggerFactory.getLogger(GetAllAccountsQueryHandler.class);

    private final AccountRepository accountRepository;

    public GetAllAccountsQueryHandler(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public AccountsResult handle(GetAllAccountsQuery query) {
        try {
            var accounts = accountRepository.findAll();

            List<AccountResult> accountResults = accounts.stream()
                    .map(account -> new AccountResult(
                            account.getId().getValue(),
                            account.getClientId(),
                            account.getAccountNumber(),
                            account.getAccountType(),
                            account.getInitialBalance(),
                            account.getCurrentBalance(),
                            account.getStatus()
                    ))
                    .toList();

            return new AccountsResult(accountResults);
        } catch (Exception ex) {
            logger.error("Unexpected error getting all accounts", ex);
            throw new RuntimeException(AccountError.ACCOUNT_UNEXPECTED_ERROR);
        }
    }
}