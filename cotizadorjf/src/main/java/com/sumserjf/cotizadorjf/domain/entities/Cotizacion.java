package com.sumserjf.cotizadorjf.domain.entities;

import com.sumserjf.cotizadorjf.domain.valueobjects.Codigo;
import com.sumserjf.cotizadorjf.domain.valueobjects.Nombre;
import com.sumserjf.cotizadorjf.domain.valueobjects.Ubicacion;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.ContratanteId;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.CotizacionId;

import java.time.Instant;
import java.util.Date;
import java.util.Objects;

public class Cotizacion {
    private CotizacionId id;
    private ContratanteId contratanteId;
    private Nombre nombre;
    private Codigo codigo;
    private Ubicacion ubicacion;
    private Date fechaInicio;
    private Date fechaFin;
    private final Instant createdAt;
    private Instant updatedAt;

    public Cotizacion(CotizacionId id, ContratanteId contratanteId, Nombre nombre, Codigo codigo, Ubicacion ubicacion, Date fechaInicio, Date fechaFin, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.contratanteId = contratanteId;
        this.nombre = nombre;
        this.codigo = codigo;
        this.ubicacion = ubicacion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static Cotizacion create(ContratanteId contratanteId, Nombre nombre, Codigo codigo, Ubicacion ubicacion, Date fechaInicio, Date fechaFin) {
        Objects.requireNonNull(contratanteId, "Contratante id no puede ser null");
        Objects.requireNonNull(nombre, "Nombre no puede ser null");
        Objects.requireNonNull(codigo, "Codigo no puede ser null");
        Objects.requireNonNull(ubicacion, "Ubicacion cannot be null");
        Objects.requireNonNull(fechaInicio, "Fecha Inicio no puede ser null");
        Objects.requireNonNull(fechaFin, "Fecha Fin no puede ser null");

        return new Cotizacion(
                CotizacionId.generate(),
                contratanteId,
                nombre,
                codigo,
                ubicacion,
                fechaInicio,
                fechaFin,
                Instant.now(),
                Instant.now()
        );
    }

    public static Cotizacion reconstitute(CotizacionId id, ContratanteId contratanteId, Nombre nombre, Codigo codigo, Ubicacion ubicacion,  Date fechaInicio, Date fechaFin, Instant createdAt, Instant updatedAt) {
        Objects.requireNonNull(id, "CotizacionId no puede ser null");
        Objects.requireNonNull(contratanteId, "Contratante id no puede ser null");
        Objects.requireNonNull(nombre, "Nombre no puede ser null");
        Objects.requireNonNull(codigo, "Codigo no puede ser null");
        Objects.requireNonNull(ubicacion, "Ubicacion no puede ser null");
        Objects.requireNonNull(fechaInicio, "Fecha Inicio no puede ser null");
        Objects.requireNonNull(fechaFin, "Fecha Fin no puede ser null");
        Objects.requireNonNull(createdAt, "Created at no puede ser null");
        Objects.requireNonNull(updatedAt, "Updated at no puede ser null");

        return new Cotizacion(
                id,
                contratanteId,
                nombre,
                codigo,
                ubicacion,
                fechaInicio,
                fechaFin,
                createdAt,
                updatedAt
        );
    }

    public CotizacionId getId() {
        return id;
    }

    public void setId(CotizacionId id) {
        this.id = id;
    }

    public ContratanteId getContratanteId() {
        return contratanteId;
    }

    public void setContratanteId(ContratanteId contratanteId) {
        this.contratanteId = contratanteId;
    }

    public Nombre getNombre() {
        return nombre;
    }

    public void setNombre(Nombre nombre) {
        this.nombre = nombre;
    }

    public Codigo getCodigo() {
        return codigo;
    }

    public void setCodigo(Codigo codigo) {
        this.codigo = codigo;
    }

    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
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
        Cotizacion cotizacion = (Cotizacion) o;
        return  Objects.equals(id, cotizacion.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Cotizacion{" +
                "id=" + id +
                ", contratanteId=" + contratanteId +
                ", nombre=" + nombre +
                ", codigo=" + codigo +
                ", ubicacion=" + ubicacion +
                ", fechaInicio=" + fechaInicio +
                ", fechaFin=" + fechaFin +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}