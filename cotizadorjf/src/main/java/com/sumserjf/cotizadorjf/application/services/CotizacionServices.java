package com.sumserjf.cotizadorjf.application.services;

import com.sumserjf.cotizadorjf.domain.entities.Cotizacion;
import com.sumserjf.cotizadorjf.domain.port.in.cotizacion.CreateCotizacionUseCase;
import com.sumserjf.cotizadorjf.domain.port.in.cotizacion.GetCotizacionUseCase;
import com.sumserjf.cotizadorjf.domain.port.out.ContratantePersistencePort;
import com.sumserjf.cotizadorjf.domain.port.out.CotizacionPersistencePort;
import com.sumserjf.cotizadorjf.domain.valueobjects.Codigo;
import com.sumserjf.cotizadorjf.domain.valueobjects.Nombre;
import com.sumserjf.cotizadorjf.domain.valueobjects.Ubicacion;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.ContratanteId;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.CotizacionId;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class CotizacionServices implements CreateCotizacionUseCase, GetCotizacionUseCase {

    private final CotizacionPersistencePort cotizacionPersistencePort;
    private final ContratantePersistencePort contratantePersistencePort;

    public CotizacionServices(CotizacionPersistencePort cotizacionPersistencePort, ContratantePersistencePort contratantePersistencePort) {
        this.cotizacionPersistencePort = cotizacionPersistencePort;
        this.contratantePersistencePort = contratantePersistencePort;
    }

    @Override
    public Cotizacion execute(CreateCotizacionCommand command) {
        ContratanteId contratanteId = ContratanteId.of(command.contratanteId());
        Nombre nombre = Nombre.of(command.nombre());
        Codigo codigo = Codigo.of(command.codigo());
        Ubicacion ubicacion = Ubicacion.of(command.ubicacion());
        Date fechaInicio = java.sql.Date.valueOf(command.fechaInicio());
        Date fechaFin = java.sql.Date.valueOf(command.fechaFin());

        Cotizacion cotizacion = Cotizacion.create(contratanteId, nombre, codigo, ubicacion, fechaInicio, fechaFin);
        return  cotizacionPersistencePort.save(cotizacion);

    }


    @Override
    public List<Cotizacion> getCotizaciones() {
        return cotizacionPersistencePort.findAll();
    }
}
