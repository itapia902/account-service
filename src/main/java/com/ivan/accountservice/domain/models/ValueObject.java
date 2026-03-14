package com.ivan.accountservice.domain.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class ValueObject {

    protected abstract Iterable<Object> getEqualityComponents();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        ValueObject other = (ValueObject) obj;

        return toList(getEqualityComponents()).equals(toList(other.getEqualityComponents()));
    }

    @Override
    public int hashCode() {
        return Objects.hash(toList(getEqualityComponents()).toArray());
    }

    private List<Object> toList(Iterable<Object> components) {
        List<Object> list = new ArrayList<>();

        for (Object component : components) {
            list.add(component);
        }
        return list;
    }
}