package com.sumserjf.cotizadorjf.domain.port.in.contratante;

import com.sumserjf.cotizadorjf.domain.entities.Contratante;
import com.sumserjf.cotizadorjf.domain.exceptions.ContratanteException;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.CotizacionId;

public interface CreateContratanteUseCase {

    Contratante execute(CreateContratanteCommand command);

    record CreateContratanteCommand (String nombre, String image) {
        public CreateContratanteCommand {
            if (nombre == null || nombre.isBlank()) {
                throw new IllegalArgumentException("nombre is null or empty");
            }
            if (image == null || image.isBlank()) {
                throw new IllegalArgumentException("image is null or empty");
            }
        }
    }
}
