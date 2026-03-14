package com.ivan.accountservice.persistence.specifications.account;

import com.ivan.accountservice.persistence.entity.AccountEntity;
import org.springframework.data.jpa.domain.Specification;

public class AccountAllSpecification {

    private AccountAllSpecification() {
    }

    public static Specification<AccountEntity> all() {
        return (root, query, criteriaBuilder) -> criteriaBuilder.conjunction();
    }
}