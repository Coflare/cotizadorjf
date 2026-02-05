package com.sumserjf.cotizadorjf.domain.port.in.cotizacion;

import com.sumserjf.cotizadorjf.domain.entities.Cotizacion;
import com.sumserjf.cotizadorjf.domain.valueobjects.Nombre;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.ContratanteId;

public interface CreateCotizacionUseCase {

    Cotizacion execute(CreateCotizacionCommand command);

    record CreateCotizacionCommand(String contratanteId, String nombre, String codigo, String ubicacion, String fechaInicio, String fechaFin) {
        public CreateCotizacionCommand {
            if (contratanteId == null || contratanteId.isEmpty()) {
                throw new IllegalArgumentException("contratanteId is null or empty");
            }
            if (nombre == null || nombre.isEmpty()) {
                throw new IllegalArgumentException("nombre is null or empty");
            }
            if (codigo == null || codigo.isEmpty()) {
                throw new IllegalArgumentException("codigo is null or empty");
            }
            if (ubicacion == null || ubicacion.isEmpty()) {
                throw new IllegalArgumentException("ubicacion is null or empty");
            }
            if (fechaInicio == null || fechaInicio.isEmpty()) {
                throw new IllegalArgumentException("fechaInicio is null or empty");
            }
            if (fechaFin == null || fechaFin.isEmpty()) {
                throw new IllegalArgumentException("fechaFin is null or empty");
            }
        }
    }

}
