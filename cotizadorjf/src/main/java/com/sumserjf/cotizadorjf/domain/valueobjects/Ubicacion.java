package com.sumserjf.cotizadorjf.domain.valueobjects;

import com.sumserjf.cotizadorjf.domain.exceptions.InvalidNameException;

import java.util.Objects;

public final class Ubicacion {
    private static final int MIN_LENGTH = 3;
    private static final int MAX_LENGTH = 100;

    private final String value;

    private Ubicacion(String value) {
        this.value = value;
    }

    public static Ubicacion of(String value) {
        validate(value);
        return new Ubicacion(value.trim());
    }

    private static void validate(String value) {
        if (value == null || value.isBlank()) {
            throw new InvalidNameException("Ubicacion Invalido");
        }
        String trimmed = value.trim();
        if (trimmed.length() < MIN_LENGTH || trimmed.length() > MAX_LENGTH) {
            throw new InvalidNameException("Ubicacion Invalido");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Ubicacion name = (Ubicacion) o;
        return Objects.equals(value, name.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }

    public String getValue() {
        return value;
    }
}
