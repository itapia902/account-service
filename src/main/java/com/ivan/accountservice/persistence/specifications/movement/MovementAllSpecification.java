package com.ivan.accountservice.persistence.specifications.movement;

import com.ivan.accountservice.persistence.entity.MovementEntity;
import org.springframework.data.jpa.domain.Specification;

public class MovementAllSpecification {

    private MovementAllSpecification() {
    }

    public static Specification<MovementEntity> all() {
        return (root, query, criteriaBuilder) -> criteriaBuilder.conjunction();
    }
}
