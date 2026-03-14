package com.ivan.accountservice.persistence.specifications.movement;

import com.ivan.accountservice.persistence.entity.MovementEntity;
import org.springframework.data.jpa.domain.Specification;
import java.time.LocalDateTime;
import java.util.UUID;

public class MovementByAccountIdAndDateBetweenSpecification {

    private MovementByAccountIdAndDateBetweenSpecification() {
    }

    public static Specification<MovementEntity> byAccountIdAndDateBetween(
            UUID accountId,
            LocalDateTime startDate,
            LocalDateTime endDate
    ) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.and(
                        criteriaBuilder.equal(root.get("account").get("accountId"), accountId),
                        criteriaBuilder.between(root.get("date"), startDate, endDate)
                );
    }
}
