package com.ivan.accountservice.persistence.specifications.account;

import com.ivan.accountservice.persistence.entity.AccountEntity;
import org.springframework.data.jpa.domain.Specification;

public class AccountByAccountNumberSpecification {

    private AccountByAccountNumberSpecification() {
    }

    public static Specification<AccountEntity> byAccountNumber(String accountNumber) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("accountNumber"), accountNumber);
    }
}