package com.sumserjf.cotizadorjf.domain.port.in.cotizacion;

import com.sumserjf.cotizadorjf.domain.entities.Cotizacion;

import java.util.List;

public interface GetCotizacionUseCase {
    List<Cotizacion> getCotizaciones();
}
