package com.sumserjf.cotizadorjf.infrastructure.adapter.in.rest.dto.request;

import jakarta.validation.constraints.NotBlank;

import java.time.Instant;

public record CreateCotizacionRequest(
        @NotBlank(message = "No puede estar en Blanco")
        String cotizacionId,
        @NotBlank(message = "No puede estar en Blanco")
        String contratanteId,
        @NotBlank(message = "No puede estar en Blanco")
        String nombre,
        @NotBlank(message = "No puede estar en Blanco")
        String codigo,
        @NotBlank(message = "No puede estar en Blanco")
        String ubicacion,
        @NotBlank(message = "No puede estar en Blanco")
        String fechaInicio,
        @NotBlank(message = "No puede estar en Blanco")
        String fechaFin,
        @NotBlank(message = "No puede estar en Blanco")
        Instant createdAt,
        @NotBlank(message = "No puede estar en Blanco")
        Instant updatedAt
) {
}
