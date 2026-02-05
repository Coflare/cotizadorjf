package com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.adapter;

import com.sumserjf.cotizadorjf.domain.entities.Empleado;
import com.sumserjf.cotizadorjf.domain.port.out.EmpleadoPersistencePort;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.EmpleadoId;
import com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.entity.EmpleadoEntity;
import com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.mapper.CotizacionMapper;
import com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.mapper.EmpleadoMapper;
import com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.repository.EmpleadoRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EmpleadoPersistenceAdapter implements EmpleadoPersistencePort {
    private final EmpleadoRepository empleadoRepository;
    private final EmpleadoMapper empleadoMapper;

    public EmpleadoPersistenceAdapter(EmpleadoRepository empleadoRepository, EmpleadoMapper empleadoMapper) {
        this.empleadoRepository = empleadoRepository;
        this.empleadoMapper = empleadoMapper;
    }

    @Override
    public Empleado save(Empleado empleado) {
        EmpleadoEntity entity = empleadoMapper.toEntity(empleado);
        EmpleadoEntity saved = empleadoRepository.save(entity);

        return new EmpleadoMapper().toDomain(saved);
    }

    @Override
    public Empleado update(Empleado empleado) {
        return null;
    }

    @Override
    public Empleado findById(EmpleadoId id) {
        return null;
    }

    @Override
    public void deleteById(EmpleadoId id) {

    }

    @Override
    public Boolean existsById(EmpleadoId id) {
        return null;
    }

    @Override
    public List<Empleado> findAll() {
        return EmpleadoMapper.toDomainList(
                empleadoRepository.findAll()
        );
    }
}
