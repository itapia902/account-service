package com.ivan.accountservice.persistence.specifications.account;

import com.ivan.accountservice.persistence.entity.AccountEntity;
import org.springframework.data.jpa.domain.Specification;

import java.util.UUID;

public class AccountByClientIdSpecification {

    private AccountByClientIdSpecification() {
    }

    public static Specification<AccountEntity> byClientId(UUID clientId) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("clientId"), clientId);
    }
}