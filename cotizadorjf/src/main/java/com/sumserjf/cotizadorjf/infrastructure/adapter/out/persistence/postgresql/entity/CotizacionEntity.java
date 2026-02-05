package com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.entity;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "cotizacion")
public class CotizacionEntity {

    @Id
    private String id;
    private String contratanteId;
    private String nombre;
    private String codigo;
    private String ubicacion;
    private String fechaInicio;
    private String fechaFin;
    private Instant createdAt;
    private Instant updatedAt;

    public CotizacionEntity() {
    }

    public CotizacionEntity(String id, String contratanteId, String nombre, String codigo, String ubicacion, String fechaInicio, String fechaFin, Instant createdAt, Instant updatedAt) {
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getContratanteId() {
        return contratanteId;
    }

    public void setContratanteId(String contratanteId) {
        this.contratanteId = contratanteId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "Cotizacion{" +
                "id=" + id +
                ", contratanteId=" + contratanteId +
                ", nombre='" + nombre + '\'' +
                ", codigo='" + codigo + '\'' +
                ", ubicacion='" + ubicacion + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
