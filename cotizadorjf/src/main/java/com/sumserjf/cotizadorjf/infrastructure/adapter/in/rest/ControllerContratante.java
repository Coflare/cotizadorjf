package com.sumserjf.cotizadorjf.infrastructure.adapter.in.rest;


import com.sumserjf.cotizadorjf.domain.entities.Contratante;
import com.sumserjf.cotizadorjf.domain.port.in.contratante.CreateContratanteUseCase;
import com.sumserjf.cotizadorjf.domain.port.in.contratante.GetContratanteUseCase;
import com.sumserjf.cotizadorjf.infrastructure.adapter.in.rest.dto.request.CreateContratanteRequest;
import com.sumserjf.cotizadorjf.infrastructure.adapter.in.rest.dto.response.ContratistaResponse;
import com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.mapper.ContratanteMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contratante")
public class ControllerContratante {

    private final CreateContratanteUseCase createContratanteUseCase;
    private final GetContratanteUseCase getContratanteUseCase;

    public ControllerContratante(CreateContratanteUseCase createContratanteUseCase, GetContratanteUseCase getContratanteUseCase) {
        this.createContratanteUseCase = createContratanteUseCase;
        this.getContratanteUseCase = getContratanteUseCase;
    }


    @CrossOrigin(origins = "http://localhost:5173/")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContratistaResponse createContratista(@RequestBody @Valid CreateContratanteRequest request) {
        CreateContratanteUseCase.CreateContratanteCommand command = new CreateContratanteUseCase.CreateContratanteCommand(
                request.nombre(),
                request.image()
        );

        return toResponse(createContratanteUseCase.execute(command));
    }

    private ContratistaResponse toResponse(Contratante contratante) {
        return new ContratistaResponse(
                contratante.getId().getValue(),
                contratante.getNombre().getValue(),
                contratante.getImage().getValue(),
                contratante.getCreatedAt(),
                contratante.getUpdatedAt()
        );
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ContratistaResponse> getContratantes() {
        return getContratanteUseCase.getContratantes()
                .stream()
                .map(contratante -> new ContratistaResponse(
                        contratante.getId().getValue(),
                        contratante.getNombre().getValue(),
                        contratante.getImage().getValue(),
                        contratante.getCreatedAt(),
                        contratante.getUpdatedAt()
                ))
                .toList();
    }
}
