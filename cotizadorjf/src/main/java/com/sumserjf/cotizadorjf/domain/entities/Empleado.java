package com.sumserjf.cotizadorjf.domain.entities;

import com.sumserjf.cotizadorjf.domain.valueobjects.Image;
import com.sumserjf.cotizadorjf.domain.valueobjects.Nombre;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.EmpleadoId;

import javax.swing.*;
import java.time.Instant;
import java.util.Date;
import java.util.Objects;

public class Empleado {
    private EmpleadoId id;
    private Nombre nombre;
    private Nombre apellido;
    private Image imagen;
    private String tipoDocumento;
    private String documento;
    private int edad;
    private final Instant createdAt;
    private Instant updatedAt;

    public Empleado(EmpleadoId id, Nombre nombre, Nombre apellido, Image imagen, String tipoDocumento, String documento, int edad, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.imagen = imagen;
        this.tipoDocumento = tipoDocumento;
        this.documento = documento;
        this.edad = edad;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static Empleado create(Nombre nombre, Nombre apellido, Image imagen, String tipoDocumento, String documento, int edad) {
        Objects.requireNonNull(nombre, "El nombre del empleado no puede ser nulo.");
        Objects.requireNonNull(apellido, "El apellido del empleado no puede ser nulo.");
        Objects.requireNonNull(imagen, "La URL de la imagen del empleado no puede ser nulo.");
        Objects.requireNonNull(tipoDocumento, "La tipo de documento no puede ser nulo.");
        Objects.requireNonNull(documento, "La documento no puede ser nulo.");
        Objects.requireNonNull(edad, "La edad no puede ser nulo.");

        return new Empleado(
                EmpleadoId.generate(), nombre, apellido, imagen, tipoDocumento, documento, edad, Instant.now(), Instant.now()
        );
    }

    public static Empleado reconstitute(EmpleadoId id, Nombre nombre, Nombre apellido, Image imagen, String tipoDocumento, String documento, int edad, Instant createdAt, Instant updatedAt) {
        Objects.requireNonNull(id, "El id empleado no puede ser nulo.");
        Objects.requireNonNull(nombre, "El nombre del empleado no puede ser nulo.");
        Objects.requireNonNull(apellido, "El apellido del empleado no puede ser nulo.");
        Objects.requireNonNull(imagen, "La URL de la imagen del empleado no puede ser nulo.");
        Objects.requireNonNull(tipoDocumento, "La tipo de documento no puede ser nulo.");
        Objects.requireNonNull(documento, "La documento no puede ser nulo.");
        Objects.requireNonNull(edad, "La edad no puede ser nulo.");
        Objects.requireNonNull(createdAt, "La creación del empleado esta llegando null");
        Objects.requireNonNull(updatedAt, "La actulizacion del empleado esta llegando null");

        return new Empleado(
                id,
                nombre,
                apellido,
                imagen,
                tipoDocumento,
                documento,
                edad,
                createdAt,
                updatedAt
        );
    }

    public EmpleadoId getId() {
        return id;
    }

    public void setId(EmpleadoId id) {
        this.id = id;
    }

    public Nombre getNombre() {
        return nombre;
    }

    public void setNombre(Nombre nombre) {
        this.nombre = nombre;
    }

    public Nombre getApellido() {
        return apellido;
    }

    public void setApellido(Nombre apellido) {
        this.apellido = apellido;
    }

    public Image getImagen() {
        return imagen;
    }

    public void setImagen(Image imagen) {
        this.imagen = imagen;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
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
        Empleado empleado = (Empleado) o;
        return  Objects.equals(id, empleado.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "id=" + id +
                ", nombre=" + nombre +
                ", apellido=" + apellido +
                ", imagen=" + imagen +
                ", tipoDocumento='" + tipoDocumento + '\'' +
                ", documento='" + documento + '\'' +
                ", edad=" + edad +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
