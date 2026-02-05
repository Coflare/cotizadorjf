package com.sumserjf.cotizadorjf.domain.exceptions;

public class ContratanteException extends RuntimeException {
    public ContratanteException(String message) {
      super(String.format("Error al crear el contratante: %s", message));
    }
}
