package com.ivan.accountservice.persistence.repository.movement;

import com.ivan.accountservice.domain.account.valueobjects.AccountId;
import com.ivan.accountservice.domain.movement.Movement;
import com.ivan.accountservice.domain.repository.MovementRepository;
import com.ivan.accountservice.domain.movement.valueobjects.MovementId;
import com.ivan.accountservice.persistence.entity.AccountEntity;
import com.ivan.accountservice.persistence.entity.MovementEntity;
import com.ivan.accountservice.persistence.repository.account.SpringDataAccountRepository;
import com.ivan.accountservice.persistence.specifications.movement.MovementAllSpecification;
import com.ivan.accountservice.persistence.specifications.movement.MovementByAccountIdAndDateBetweenSpecification;
import com.ivan.accountservice.persistence.specifications.movement.MovementByAccountIdSpecification;
import com.ivan.accountservice.persistence.specifications.movement.MovementByIdSpecification;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class MovementRepositoryImpl implements MovementRepository {

    private final SpringDataMovementRepository springDataMovementRepository;
    private final SpringDataAccountRepository springDataAccountRepository;

    public MovementRepositoryImpl(
            SpringDataMovementRepository springDataMovementRepository,
            SpringDataAccountRepository springDataAccountRepository
    ) {
        this.springDataMovementRepository = springDataMovementRepository;
        this.springDataAccountRepository = springDataAccountRepository;
    }

    @Override
    public Movement save(Movement movement) {
        AccountEntity accountEntity = springDataAccountRepository.findById(movement.getAccountId().getValue())
                .orElseThrow();

        MovementEntity entity = new MovementEntity(
                movement.getId().getValue(),
                accountEntity,
                movement.getDate(),
                movement.getMovementType(),
                movement.getValue(),
                movement.getBalance()
        );

        MovementEntity saved = springDataMovementRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<Movement> findById(MovementId id) {
        return springDataMovementRepository
                .findOne(MovementByIdSpecification.byId(id.getValue()))
                .map(this::toDomain);
    }

    @Override
    public List<Movement> findAll() {
        return springDataMovementRepository
                .findAll(MovementAllSpecification.all())
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public List<Movement> findByAccountId(AccountId accountId) {
        return springDataMovementRepository
                .findAll(MovementByAccountIdSpecification.byAccountId(accountId.getValue()))
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public List<Movement> findByAccountIdAndDateBetween(AccountId accountId, LocalDateTime startDate, LocalDateTime endDate) {
        return springDataMovementRepository
                .findAll(MovementByAccountIdAndDateBetweenSpecification.byAccountIdAndDateBetween(
                        accountId.getValue(),
                        startDate,
                        endDate
                ))
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public void deleteById(MovementId id) {
        springDataMovementRepository.deleteById(id.getValue());
    }

    @Override
    public void deleteByAccountId(AccountId accountId) {
        List<MovementEntity> movements = springDataMovementRepository
                .findAll(MovementByAccountIdSpecification.byAccountId(accountId.getValue()));

        springDataMovementRepository.deleteAll(movements);
    }

    private Movement toDomain(MovementEntity entity) {
        return Movement.restore(
                MovementId.from(entity.getMovementId()),
                AccountId.from(entity.getAccount().getAccountId()),
                entity.getDate(),
                entity.getMovementType(),
                entity.getValue(),
                entity.getBalance()
        );
    }
}