package com.ivan.accountservice.domain.account;

import com.ivan.accountservice.domain.account.valueobjects.AccountId;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
public class Account {

    private AccountId id;
    private UUID clientId;
    private String accountNumber;
    private String accountType;
    private BigDecimal initialBalance;
    private BigDecimal currentBalance;
    private Boolean status;

    protected Account() {
    }

    private Account(
            AccountId id,
            UUID clientId,
            String accountNumber,
            String accountType,
            BigDecimal initialBalance,
            BigDecimal currentBalance,
            Boolean status
    ) {
        this.id = id;
        this.clientId = clientId;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.initialBalance = initialBalance;
        this.currentBalance = currentBalance;
        this.status = status;
    }

    public static Account create(
            UUID clientId,
            String accountNumber,
            String accountType,
            BigDecimal initialBalance,
            Boolean status
    ) {
        return new Account(
                AccountId.createUnique(),
                clientId,
                accountNumber,
                accountType,
                initialBalance,
                initialBalance,
                status
        );
    }

    public static Account restore(
            AccountId id,
            UUID clientId,
            String accountNumber,
            String accountType,
            BigDecimal initialBalance,
            BigDecimal currentBalance,
            Boolean status
    ) {
        return new Account(
                id,
                clientId,
                accountNumber,
                accountType,
                initialBalance,
                currentBalance,
                status
        );
    }

    public void update(
            String accountNumber,
            String accountType,
            BigDecimal initialBalance,
            Boolean status
    ) {
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.initialBalance = initialBalance;
        this.status = status;
    }

    public void updateCurrentBalance(BigDecimal currentBalance) {
        this.currentBalance = currentBalance;
    }
}