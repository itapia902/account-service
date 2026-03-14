package com.ivan.accountservice.domain.account.valueobjects;

import com.ivan.accountservice.domain.models.ValueObject;
import lombok.Getter;

import java.util.List;
import java.util.UUID;

@Getter
public class AccountId extends ValueObject {

    private final UUID value;

    private AccountId(UUID value) {
        this.value = value;
    }

    public static AccountId createUnique() {
        return new AccountId(UUID.randomUUID());
    }

    public static AccountId from(UUID id) {
        return new AccountId(id);
    }

    @Override
    protected Iterable<Object> getEqualityComponents() {
        return List.of(value);
    }

    @Override
    public String toString() {
        return value.toString();
    }
}