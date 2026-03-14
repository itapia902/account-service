package com.ivan.accountservice.domain.movement.valueobjects;
import com.ivan.accountservice.domain.models.ValueObject;
import lombok.Getter;
import java.util.List;
import java.util.UUID;

@Getter
public class MovementId extends ValueObject {

    private final UUID value;

    private MovementId(UUID value) {
        this.value = value;
    }

    public static MovementId createUnique() {
        return new MovementId(UUID.randomUUID());
    }

    public static MovementId from(UUID id) {
        return new MovementId(id);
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