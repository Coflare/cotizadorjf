package com.sumserjf.cotizadorjf.domain.port.out;

import com.sumserjf.cotizadorjf.domain.entities.Contratante;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.ContratanteId;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.CotizacionId;

import java.util.List;

public interface ContratantePersistencePort {
    Contratante save(Contratante contratante);
    Contratante update(Contratante contratante);
    Contratante findById(ContratanteId id);
    Contratante findByCotizacionId(CotizacionId cotizacionId);
    void deleteById(ContratanteId id);
    Boolean existsById(ContratanteId id);
    List<Contratante> findAll();
}
