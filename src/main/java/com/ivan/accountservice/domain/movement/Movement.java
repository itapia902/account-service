package com.ivan.accountservice.domain.movement;

import com.ivan.accountservice.domain.account.valueobjects.AccountId;
import com.ivan.accountservice.domain.movement.valueobjects.MovementId;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
public class Movement {

    private MovementId id;
    private AccountId accountId;
    private LocalDateTime date;
    private String movementType;
    private BigDecimal value;
    private BigDecimal balance;

    protected Movement() {
    }

    private Movement(
            MovementId id,
            AccountId accountId,
            LocalDateTime date,
            String movementType,
            BigDecimal value,
            BigDecimal balance
    ) {
        this.id = id;
        this.accountId = accountId;
        this.date = date;
        this.movementType = movementType;
        this.value = value;
        this.balance = balance;
    }

    public static Movement create(
            AccountId accountId,
            LocalDateTime date,
            String movementType,
            BigDecimal value,
            BigDecimal balance
    ) {
        return new Movement(
                MovementId.createUnique(),
                accountId,
                date,
                movementType,
                value,
                balance
        );
    }

    public static Movement restore(
            MovementId id,
            AccountId accountId,
            LocalDateTime date,
            String movementType,
            BigDecimal value,
            BigDecimal balance
    ) {
        return new Movement(
                id,
                accountId,
                date,
                movementType,
                value,
                balance
        );
    }

    public void update(
            LocalDateTime date,
            String movementType,
            BigDecimal value,
            BigDecimal balance
    ) {
        this.date = date;
        this.movementType = movementType;
        this.value = value;
        this.balance = balance;
    }
}