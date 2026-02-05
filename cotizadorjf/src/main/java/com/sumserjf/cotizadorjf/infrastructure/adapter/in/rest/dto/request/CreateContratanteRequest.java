package com.sumserjf.cotizadorjf.infrastructure.adapter.in.rest.dto.request;

import jakarta.validation.constraints.NotBlank;

public record CreateContratanteRequest(
        @NotBlank(message = "No puede estar en Blanco")
        String nombre,

        @NotBlank(message = "No puede estar en Blanco")
        String image
){}
