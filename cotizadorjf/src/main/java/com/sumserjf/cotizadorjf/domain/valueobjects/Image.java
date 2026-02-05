package com.sumserjf.cotizadorjf.domain.valueobjects;

import com.sumserjf.cotizadorjf.domain.exceptions.InvalidNameException;

import java.util.Objects;

public final class Image {
    private static final int MIN_LENGTH = 3;
    private static final int MAX_LENGTH = 100;

    private final String value;

    private Image(String value) {
        this.value = value;
    }

    public static Image of(String value) {
        validate(value);
        return new Image(value.trim());
    }

    private static void validate(String value) {
        if (value == null || value.isBlank()) {
            throw new InvalidNameException("Image Invalido");
        }
        String trimmed = value.trim();
        if (trimmed.length() < MIN_LENGTH || trimmed.length() > MAX_LENGTH) {
            throw new InvalidNameException("Image Invalido");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Image url = (Image) o;
        return Objects.equals(value, url.value);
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
