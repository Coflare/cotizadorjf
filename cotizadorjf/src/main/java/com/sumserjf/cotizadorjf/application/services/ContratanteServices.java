package com.sumserjf.cotizadorjf.application.services;

import com.sumserjf.cotizadorjf.domain.entities.Contratante;
import com.sumserjf.cotizadorjf.domain.exceptions.ContratanteException;
import com.sumserjf.cotizadorjf.domain.port.in.contratante.CreateContratanteUseCase;
import com.sumserjf.cotizadorjf.domain.port.in.contratante.GetContratanteUseCase;
import com.sumserjf.cotizadorjf.domain.port.out.ContratantePersistencePort;
import com.sumserjf.cotizadorjf.domain.port.out.CotizacionPersistencePort;
import com.sumserjf.cotizadorjf.domain.valueobjects.Image;
import com.sumserjf.cotizadorjf.domain.valueobjects.Nombre;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.CotizacionId;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@Service
public class ContratanteServices implements CreateContratanteUseCase, GetContratanteUseCase {

    private final ContratantePersistencePort contratantePersistencePort;
    private final CotizacionPersistencePort cotizacionPersistencePort;

    public ContratanteServices(ContratantePersistencePort contratantePersistencePort, CotizacionPersistencePort cotizacionPersistencePort) {
        this.contratantePersistencePort = contratantePersistencePort;
        this.cotizacionPersistencePort = cotizacionPersistencePort;
    }

    @Override
    public Contratante execute(CreateContratanteCommand command) {
        Nombre nombre = Nombre.of(command.nombre());
        Image image = Image.of(command.image());

        Contratante contratante = Contratante.create(nombre, image);

        return contratantePersistencePort.save(contratante);
    }

    @Override
    public List<Contratante> getContratantes() {
        return contratantePersistencePort.findAll();
    }
}


