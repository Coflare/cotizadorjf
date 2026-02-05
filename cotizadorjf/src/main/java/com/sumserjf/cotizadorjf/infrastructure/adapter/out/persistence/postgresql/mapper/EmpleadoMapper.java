package com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.mapper;

import com.sumserjf.cotizadorjf.domain.entities.Cotizacion;
import com.sumserjf.cotizadorjf.domain.entities.Empleado;
import com.sumserjf.cotizadorjf.domain.valueobjects.Image;
import com.sumserjf.cotizadorjf.domain.valueobjects.Nombre;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.EmpleadoId;
import com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.entity.CotizacionEntity;
import com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.entity.EmpleadoEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EmpleadoMapper {
    public EmpleadoEntity toEntity(Empleado empleado) {
        return new EmpleadoEntity(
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

    public static Empleado toDomain(EmpleadoEntity empleadoEntity) {
        return Empleado.reconstitute(
                EmpleadoId.of(empleadoEntity.getId()),
                Nombre.of(empleadoEntity.getNombre()),
                Nombre.of(empleadoEntity.getApellido()),
                Image.of(empleadoEntity.getImagen()),
                String.valueOf(empleadoEntity.getTipoDocumento()),
                String.valueOf(empleadoEntity.getDocumento()),
                empleadoEntity.getEdad(),
                empleadoEntity.getCreatedAt(),
                empleadoEntity.getUpdatedAt()
        );
    }

    public static List<Empleado> toDomainList(List<EmpleadoEntity> entities) {
        return entities.stream()
                .map(EmpleadoMapper::toDomain)
                .toList();
    }
}
