package com.sumserjf.cotizadorjf.infrastructure.adapter.in.rest.dto.response;

import java.time.Instant;

public record CotizacionResponse(
        String cotizacionId,
        String contratistaId,
        String nombre,
        String codigo,
        String ubicacion,
        String fechaInicio,
        String fechaFin,
        Instant createdAt,
        Instant updatedAt
) {
}
