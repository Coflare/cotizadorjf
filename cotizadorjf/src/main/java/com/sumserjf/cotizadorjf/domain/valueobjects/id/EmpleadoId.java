package com.sumserjf.cotizadorjf.domain.valueobjects.id;

import java.util.Objects;
import java.util.UUID;

public class EmpleadoId {
    private final String value;

    public EmpleadoId(String value) {
        this.value = value;
    }

    public static EmpleadoId of(String value) {
        if(value ==  null) {
            throw new IllegalArgumentException("Empleado id no sea null o en blanco");
        }
        return new EmpleadoId(value);
    }
    public static EmpleadoId generate() {
        return new EmpleadoId(UUID.randomUUID().toString());
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmpleadoId EmpleadoId = (EmpleadoId) o;
        return Objects.equals(value, EmpleadoId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}
