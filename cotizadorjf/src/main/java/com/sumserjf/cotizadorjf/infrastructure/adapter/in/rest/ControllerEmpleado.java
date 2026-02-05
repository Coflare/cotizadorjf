package com.sumserjf.cotizadorjf.infrastructure.adapter.in.rest;

import com.sumserjf.cotizadorjf.domain.entities.Empleado;
import com.sumserjf.cotizadorjf.domain.port.in.empleado.CreateEmpleadoUseCase;
import com.sumserjf.cotizadorjf.domain.port.in.empleado.GetEmpleadoUseCase;
import com.sumserjf.cotizadorjf.infrastructure.adapter.in.rest.dto.request.CreateEmpleadoRequest;
import com.sumserjf.cotizadorjf.infrastructure.adapter.in.rest.dto.response.CotizacionResponse;
import com.sumserjf.cotizadorjf.infrastructure.adapter.in.rest.dto.response.EmpleadoResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empleado")
public class ControllerEmpleado {

    private final CreateEmpleadoUseCase createEmpleadoUseCase;
    private final GetEmpleadoUseCase getEmpleadoUseCase;

    public ControllerEmpleado(CreateEmpleadoUseCase createEmpleadoUseCase, GetEmpleadoUseCase getEmpleadoUseCase) {
        this.createEmpleadoUseCase = createEmpleadoUseCase;
        this.getEmpleadoUseCase = getEmpleadoUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmpleadoResponse createEmpleado(@RequestBody @Valid CreateEmpleadoRequest request) {
        CreateEmpleadoUseCase.CreateEmpleadoCommand command = new CreateEmpleadoUseCase.CreateEmpleadoCommand(
                request.nombre(),
                request.apellido(),
                request.imagen(),
                request.tipoDocumento(),
                request.documento(),
                request.edad()
        );
        return toResponse(createEmpleadoUseCase.execute(command));

    }

    public EmpleadoResponse toResponse(Empleado empleado) {
        return new EmpleadoResponse(
                empleado.getId().getValue(),
                empleado.getNombre().getValue(),
                empleado.getApellido().getValue(),
                empleado.getImagen().getValue(),
                empleado.getTipoDocumento(),
                empleado.getDocumento(),
                empleado.getEdad(),
                empleado.getCreatedAt(),
                empleado.getUpdatedAt()
        );
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    private List<EmpleadoResponse> getEmpleados() {
        return getEmpleadoUseCase.getEmpleados()
                .stream()
                .map(empleado -> new EmpleadoResponse(
                        empleado.getId().getValue(),
                        empleado.getNombre().getValue(),
                        empleado.getApellido().getValue(),
                        empleado.getImagen().getValue(),
                        empleado.getTipoDocumento(),
                        empleado.getDocumento(),
                        empleado.getEdad(),
                        empleado.getCreatedAt(),
                        empleado.getUpdatedAt()
                ))
                .toList();
    }
}
