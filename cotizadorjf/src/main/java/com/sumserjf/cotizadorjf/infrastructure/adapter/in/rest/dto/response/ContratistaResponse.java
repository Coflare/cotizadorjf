package com.sumserjf.cotizadorjf.infrastructure.adapter.in.rest.dto.response;

import java.time.Instant;

public record ContratistaResponse (
        String contratistaId,
        String nombre,
        String image,
        Instant createdAt,
        Instant updatedAt
) {

}
