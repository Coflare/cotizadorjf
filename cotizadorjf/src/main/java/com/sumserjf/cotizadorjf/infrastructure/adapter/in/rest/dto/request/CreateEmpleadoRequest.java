package com.sumserjf.cotizadorjf.infrastructure.adapter.in.rest.dto.request;

import jakarta.validation.constraints.NotBlank;

import java.time.Instant;

public record CreateEmpleadoRequest(
        @NotBlank(message = "No puede estar en Blanco")
        String empleadoId,
        @NotBlank(message = "No puede estar en Blanco")
        String nombre,
        @NotBlank(message = "No puede estar en Blanco")
        String apellido,
        @NotBlank(message = "No puede estar en Blanco")
        String imagen,
        @NotBlank(message = "No puede estar en Blanco")
        String tipoDocumento,
        @NotBlank(message = "No puede estar en Blanco")
        String documento,
        @NotBlank(message = "No puede estar en Blanco")
        int edad,
        @NotBlank(message = "No puede estar en Blanco")
        Instant createAt,
        @NotBlank(message = "No puede estar en Blanco")
        Instant updatedAt
) {}
