package com.sumserjf.cotizadorjf.infrastructure.adapter.in.rest;

import com.sumserjf.cotizadorjf.domain.entities.Cotizacion;
import com.sumserjf.cotizadorjf.domain.port.in.cotizacion.CreateCotizacionUseCase;
import com.sumserjf.cotizadorjf.domain.port.in.cotizacion.GetCotizacionUseCase;
import com.sumserjf.cotizadorjf.infrastructure.adapter.in.rest.dto.request.CreateCotizacionRequest;
import com.sumserjf.cotizadorjf.infrastructure.adapter.in.rest.dto.response.CotizacionResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cotizacion")
public class ControllerCotizacion {

    private final CreateCotizacionUseCase createCotizacionUseCase;
    private final GetCotizacionUseCase getCotizacionUseCase;

    public ControllerCotizacion(CreateCotizacionUseCase createCotizacionUseCase, GetCotizacionUseCase getCotizacionUseCase) {
        this.createCotizacionUseCase = createCotizacionUseCase;
        this.getCotizacionUseCase = getCotizacionUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CotizacionResponse crearCotizacion(@RequestBody @Valid CreateCotizacionRequest request) {
        CreateCotizacionUseCase.CreateCotizacionCommand command = new CreateCotizacionUseCase.CreateCotizacionCommand(
                request.contratanteId(),
                request.nombre(),
                request.codigo(),
                request.ubicacion(),
                request.fechaInicio(),
                request.fechaFin()
        );
        return toResponse(createCotizacionUseCase.execute(command));
    }

    private CotizacionResponse toResponse(Cotizacion cotizacion){
        return new CotizacionResponse(
                cotizacion.getId().getValue(),
                cotizacion.getContratanteId().getValue(),
                cotizacion.getNombre().getValue(),
                cotizacion.getCodigo().getValue(),
                cotizacion.getUbicacion().getValue(),
                cotizacion.getFechaInicio().toString(),
                cotizacion.getFechaFin().toString(),
                cotizacion.getCreatedAt(),
                cotizacion.getUpdatedAt()
        );
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    private List<CotizacionResponse> getCotizaciones() {
        return getCotizacionUseCase.getCotizaciones()
                .stream()
                .map(cotizacion -> new CotizacionResponse(
                        cotizacion.getId().getValue(),
                        cotizacion.getContratanteId().getValue(),
                        cotizacion.getNombre().getValue(),
                        cotizacion.getCodigo().getValue(),
                        cotizacion.getUbicacion().getValue(),
                        cotizacion.getFechaInicio().toString(),
                        cotizacion.getFechaFin().toString(),
                        cotizacion.getCreatedAt(),
                        cotizacion.getUpdatedAt()
                ))
                .toList();
    }
}
