package com.sumserjf.cotizadorjf.infrastructure.config;

import com.sumserjf.cotizadorjf.application.services.ContratanteServices;
import com.sumserjf.cotizadorjf.application.services.CotizacionServices;
import com.sumserjf.cotizadorjf.application.services.EmpleadoServices;
import com.sumserjf.cotizadorjf.domain.port.in.contratante.CreateContratanteUseCase;
import com.sumserjf.cotizadorjf.domain.port.in.cotizacion.CreateCotizacionUseCase;
import com.sumserjf.cotizadorjf.domain.port.in.empleado.CreateEmpleadoUseCase;
import com.sumserjf.cotizadorjf.domain.port.in.empleado.GetEmpleadoUseCase;
import com.sumserjf.cotizadorjf.domain.port.out.ContratantePersistencePort;
import com.sumserjf.cotizadorjf.domain.port.out.CotizacionPersistencePort;
import org.springframework.context.annotation.Bean;

public class BeanConfiguration {

    // Contratante
    @Bean
    public ContratanteServices contratanteServices(ContratantePersistencePort contratantePersistencePort, CotizacionPersistencePort cotizacionPersistencePort) {
        return new ContratanteServices(contratantePersistencePort, cotizacionPersistencePort);
    }

    @Bean
    public CreateContratanteUseCase createContratanteUseCase(ContratanteServices contratanteServices) {
        return contratanteServices;
    }

    // Cotizacion
    @Bean
    public CotizacionServices cotizacionServices(ContratantePersistencePort contratantePersistencePort, CotizacionPersistencePort cotizacionPersistencePort) {
        return new CotizacionServices(cotizacionPersistencePort, contratantePersistencePort);
    }

    @Bean
    public CreateCotizacionUseCase createCotizacionUseCase(CotizacionServices cotizacionServices) {
        return cotizacionServices;
    }

}
