package com.sumserjf.cotizadorjf.domain.port.in.contratante;

import com.sumserjf.cotizadorjf.domain.entities.Contratante;

import java.util.List;

public interface GetContratanteUseCase {
    List<Contratante> getContratantes();
}
