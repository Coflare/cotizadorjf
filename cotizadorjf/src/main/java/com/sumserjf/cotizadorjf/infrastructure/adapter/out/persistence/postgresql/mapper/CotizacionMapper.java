package com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.mapper;

import com.sumserjf.cotizadorjf.domain.entities.Cotizacion;
import com.sumserjf.cotizadorjf.domain.valueobjects.Codigo;
import com.sumserjf.cotizadorjf.domain.valueobjects.Nombre;
import com.sumserjf.cotizadorjf.domain.valueobjects.Ubicacion;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.ContratanteId;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.CotizacionId;
import com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.entity.CotizacionEntity;
import org.springframework.stereotype.Component;

import java.sql.Date;
import java.text.DateFormat;
import java.util.List;

@Component
public class CotizacionMapper {
    public CotizacionEntity toEntity(Cotizacion cotizacion) {
        return new CotizacionEntity(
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

    public static Cotizacion toDomain(CotizacionEntity cotizacionEntity) {
        return Cotizacion.reconstitute(
                CotizacionId.of(cotizacionEntity.getId()),
                ContratanteId.of(cotizacionEntity.getContratanteId()),
                Nombre.of(cotizacionEntity.getNombre()),
                Codigo.of(cotizacionEntity.getCodigo()),
                Ubicacion.of(cotizacionEntity.getUbicacion()),
                Date.valueOf(cotizacionEntity.getFechaInicio()),
                Date.valueOf(cotizacionEntity.getFechaFin()),
                cotizacionEntity.getCreatedAt(),
                cotizacionEntity.getUpdatedAt()
        );
    }

    public static List<Cotizacion> toDomainList(List<CotizacionEntity> entities) {
        return entities.stream()
                .map(CotizacionMapper::toDomain)
                .toList();
    }

}
