package com.ivan.accountservice.domain.repository;

import com.ivan.accountservice.domain.account.Account;
import com.ivan.accountservice.domain.account.valueobjects.AccountId;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AccountRepository {

    Account save(Account account);

    Optional<Account> findById(AccountId id);

    Optional<Account> findByAccountNumber(String accountNumber);

    List<Account> findAll();

    List<Account> findByClientId(UUID clientId);

    void deleteById (AccountId id);

}