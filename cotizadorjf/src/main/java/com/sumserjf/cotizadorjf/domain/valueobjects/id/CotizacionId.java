package com.sumserjf.cotizadorjf.domain.valueobjects.id;

import java.util.Objects;
import java.util.UUID;

public class CotizacionId {
    private final String value;

    public CotizacionId(String value) {
        this.value = value;
    }

    public static CotizacionId of(String value) {
        if(value ==  null) {
            throw new IllegalArgumentException("Cotizacion id no sea null o en blanco");
        }
        return new CotizacionId(value);
    }

    public static CotizacionId generate() {
        return new CotizacionId(UUID.randomUUID().toString());
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CotizacionId cotizacionId = (CotizacionId) o;
        return Objects.equals(value, cotizacionId.value);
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
