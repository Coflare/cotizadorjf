package com.sumserjf.cotizadorjf.domain.exceptions;

public class CotizacionException extends DomainException {
    // Aqui se va a buscar por ID
    public CotizacionException(String message) {
        super(String.format("El Id de Cotización no se encuentra: ",  message));
    }
}
