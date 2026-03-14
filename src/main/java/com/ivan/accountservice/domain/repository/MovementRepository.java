package com.ivan.accountservice.domain.repository;

import com.ivan.accountservice.domain.account.valueobjects.AccountId;
import com.ivan.accountservice.domain.movement.Movement;
import com.ivan.accountservice.domain.movement.valueobjects.MovementId;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface MovementRepository {

    Movement save(Movement movement);

    Optional<Movement> findById(MovementId id);

    List<Movement> findAll();

    List<Movement> findByAccountId(AccountId accountId);

    List<Movement> findByAccountIdAndDateBetween(AccountId accountId, LocalDateTime startDate, LocalDateTime endDate);

    void deleteById(MovementId id);

    void deleteByAccountId(AccountId accountId);
}