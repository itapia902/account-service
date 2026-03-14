package com.ivan.accountservice.persistence.specifications.account;

import com.ivan.accountservice.persistence.entity.AccountEntity;
import org.springframework.data.jpa.domain.Specification;

import java.util.UUID;

public class AccountByIdSpecification {

    private AccountByIdSpecification() {
    }

    public static Specification<AccountEntity> byId(UUID accountId) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("accountId"), accountId);
    }
}