package com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "contratante")
public class ContratanteEntity {

    @Id
    private String id;
    private String nombre;
    private String image;
    private Instant createdAt;
    private Instant updatedAt;

    public ContratanteEntity() {
    }

    public ContratanteEntity(String id, String nombre, String image, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.nombre = nombre;
        this.image = image;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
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
}
