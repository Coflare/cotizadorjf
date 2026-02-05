package com.sumserjf.cotizadorjf.domain.entities;

import com.sumserjf.cotizadorjf.domain.valueobjects.Image;
import com.sumserjf.cotizadorjf.domain.valueobjects.Nombre;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.ContratanteId;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.CotizacionId;
import com.sumserjf.cotizadorjf.infrastructure.adapter.in.rest.dto.response.ContratistaResponse;

import java.time.Instant;
import java.util.Objects;

public class Contratante {
    private final ContratanteId id;
    private Nombre nombre;
    private Image image;
    private final Instant createdAt;
    private Instant updatedAt;

    public Contratante(ContratanteId id, Nombre nombre, Image image, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.nombre = nombre;
        this.image = image;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static Contratante create(Nombre nombre, Image image) {
        Objects.requireNonNull(nombre, "nombre No puede ser nulo.");
        Objects.requireNonNull(image, "image No puede ser nulo.");

        Instant now = Instant.now();

        return new Contratante(
                ContratanteId.generate(),
                nombre,
                image,
                now,
                now
        );
    }

    public static Contratante reconstitute(ContratanteId id, Nombre nombre, Image image, Instant createdAt, Instant updatedAt) {
        Objects.requireNonNull(id, "id No puede ser nulo.");
        Objects.requireNonNull(nombre, "nombre No puede ser nulo.");
        Objects.requireNonNull(image, "image No puede ser nulo.");
        Objects.requireNonNull(createdAt, "createdAt No puede ser nulo.");
        Objects.requireNonNull(updatedAt, "updatedAt No puede ser nulo.");

        return new Contratante(
                id,
                nombre,
                image,
                createdAt,
                updatedAt
        );
    }

    public ContratanteId getId() {
        return id;
    }

    public Nombre getNombre() {
        return nombre;
    }

    public void setNombre(Nombre nombre) {
        this.nombre = nombre;
    }

    public Image getImage() {
        return image;
    }

    public void setImage(Image image) {
        this.image = image;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Contratante contratante = (Contratante) o;
        return Objects.equals(id, contratante.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Contratante{" +
                "id=" + id +
                ", nombre=" + nombre +
                ", image=" + image +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
