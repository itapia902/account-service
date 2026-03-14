package com.ivan.accountservice.persistence.repository.account;

import com.ivan.accountservice.domain.account.Account;
import com.ivan.accountservice.domain.repository.AccountRepository;
import com.ivan.accountservice.domain.account.valueobjects.AccountId;
import com.ivan.accountservice.persistence.entity.AccountEntity;
import com.ivan.accountservice.persistence.specifications.account.AccountAllSpecification;
import com.ivan.accountservice.persistence.specifications.account.AccountByAccountNumberSpecification;
import com.ivan.accountservice.persistence.specifications.account.AccountByClientIdSpecification;
import com.ivan.accountservice.persistence.specifications.account.AccountByIdSpecification;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class AccountRepositoryImpl implements AccountRepository {

    private final SpringDataAccountRepository springDataAccountRepository;

    public AccountRepositoryImpl(SpringDataAccountRepository springDataAccountRepository) {
        this.springDataAccountRepository = springDataAccountRepository;
    }

    @Override
    public Account save(Account account) {
        AccountEntity entity = toEntity(account);
        AccountEntity savedEntity = springDataAccountRepository.save(entity);
        return toDomain(savedEntity);
    }

    @Override
    public Optional<Account> findById(AccountId id) {
        return springDataAccountRepository
                .findOne(AccountByIdSpecification.byId(id.getValue()))
                .map(this::toDomain);
    }

    @Override
    public Optional<Account> findByAccountNumber(String accountNumber) {
        return springDataAccountRepository
                .findOne(AccountByAccountNumberSpecification.byAccountNumber(accountNumber))
                .map(this::toDomain);
    }

    @Override
    public List<Account> findAll() {
        return springDataAccountRepository
                .findAll(AccountAllSpecification.all())
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public List<Account> findByClientId(UUID clientId) {
        return springDataAccountRepository
                .findAll(AccountByClientIdSpecification.byClientId(clientId))
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public void deleteById(AccountId id) {
        springDataAccountRepository.deleteById(id.getValue());
    }

    private AccountEntity toEntity(Account account) {
        return new AccountEntity(
                account.getId().getValue(),
                account.getClientId(),
                account.getAccountNumber(),
                account.getAccountType(),
                account.getInitialBalance(),
                account.getCurrentBalance(),
                account.getStatus()
        );
    }

    private Account toDomain(AccountEntity entity) {
        return Account.restore(
                AccountId.from(entity.getAccountId()),
                entity.getClientId(),
                entity.getAccountNumber(),
                entity.getAccountType(),
                entity.getInitialBalance(),
                entity.getCurrentBalance(),
                entity.getStatus()
        );
    }
}