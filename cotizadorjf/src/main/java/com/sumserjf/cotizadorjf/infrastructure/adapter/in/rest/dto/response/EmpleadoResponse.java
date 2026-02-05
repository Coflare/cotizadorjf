package com.sumserjf.cotizadorjf.infrastructure.adapter.in.rest.dto.response;

import com.sumserjf.cotizadorjf.domain.valueobjects.Image;
import com.sumserjf.cotizadorjf.domain.valueobjects.Nombre;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.EmpleadoId;

import java.time.Instant;

public record EmpleadoResponse(
        String empleadoId,
        String nombre,
        String apellido,
        String imagen,
        String tipoDocumento,
        String documento,
        int edad,
        Instant createAt,
        Instant updatedAt
) {}
