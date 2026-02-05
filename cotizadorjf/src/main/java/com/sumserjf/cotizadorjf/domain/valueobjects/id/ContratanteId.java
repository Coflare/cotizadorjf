package com.sumserjf.cotizadorjf.domain.valueobjects.id;

import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class ContratanteId {
    private final String value;

    public ContratanteId(String value) {
        this.value = value;
    }

    public static ContratanteId of(String value) {
        if(value ==  null) {
            throw new IllegalArgumentException("Contrantante id no sea null o en blanco");
        }
        return new ContratanteId(value);
    }

    public static ContratanteId generate() {
        return new ContratanteId(UUID.randomUUID().toString());
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ContratanteId ContratanteId = (ContratanteId) o;
        return Objects.equals(value, ContratanteId.value);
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
