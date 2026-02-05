package com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.mapper;

import com.sumserjf.cotizadorjf.domain.entities.Contratante;
import com.sumserjf.cotizadorjf.domain.valueobjects.Image;
import com.sumserjf.cotizadorjf.domain.valueobjects.Nombre;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.ContratanteId;
import com.sumserjf.cotizadorjf.infrastructure.adapter.in.rest.dto.response.ContratistaResponse;
import com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.entity.ContratanteEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ContratanteMapper {
    public ContratanteEntity toEntity(Contratante contratante) {
        return new ContratanteEntity(
                contratante.getId().getValue(),
                contratante.getNombre().getValue(),
                contratante.getImage().getValue(),
                contratante.getCreatedAt(),
                contratante.getUpdatedAt()
        );
    }

    public static Contratante toDomain(ContratanteEntity contratanteEntity) {
        return Contratante.reconstitute(
                ContratanteId.of(contratanteEntity.getId()),
                Nombre.of(contratanteEntity.getNombre()),
                Image.of(contratanteEntity.getImage()),
                contratanteEntity.getCreatedAt(),
                contratanteEntity.getUpdatedAt()
        );
    }

    public static List<Contratante> toDomainList(List<ContratanteEntity> entities) {
        return entities.stream()
                .map(ContratanteMapper::toDomain)
                .toList();
    }
}
