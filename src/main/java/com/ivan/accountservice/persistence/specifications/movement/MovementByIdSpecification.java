package com.ivan.accountservice.persistence.specifications.movement;

import com.ivan.accountservice.persistence.entity.MovementEntity;
import org.springframework.data.jpa.domain.Specification;

import java.util.UUID;

public class MovementByIdSpecification {

    private MovementByIdSpecification() {
    }

    public static Specification<MovementEntity> byId(UUID movementId) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("movementId"), movementId);
    }
}