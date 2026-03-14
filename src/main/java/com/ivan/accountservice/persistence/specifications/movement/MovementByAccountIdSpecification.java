package com.ivan.accountservice.persistence.specifications.movement;

import com.ivan.accountservice.persistence.entity.MovementEntity;
import org.springframework.data.jpa.domain.Specification;

import java.util.UUID;

public class MovementByAccountIdSpecification {

    private MovementByAccountIdSpecification() {
    }

    public static Specification<MovementEntity> byAccountId(UUID accountId) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("account").get("accountId"), accountId);
    }
}