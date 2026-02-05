package com.sumserjf.cotizadorjf.domain.port.out;

import com.sumserjf.cotizadorjf.domain.entities.Cotizacion;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.ContratanteId;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.CotizacionId;

import java.util.List;

public interface CotizacionPersistencePort {
    Cotizacion save(Cotizacion cotizacion);
    Cotizacion update(Cotizacion cotizacion);
    Cotizacion findById(CotizacionId id);
    Cotizacion findByContratanteId(ContratanteId contratanteId);
    void delete(Cotizacion cotizacion);
    Boolean existsById(CotizacionId id);
    List<Cotizacion> findAll();
}
