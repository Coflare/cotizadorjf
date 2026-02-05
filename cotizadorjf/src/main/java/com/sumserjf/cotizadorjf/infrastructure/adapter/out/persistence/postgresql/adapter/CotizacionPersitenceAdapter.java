package com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.adapter;

import com.sumserjf.cotizadorjf.domain.entities.Cotizacion;
import com.sumserjf.cotizadorjf.domain.port.out.CotizacionPersistencePort;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.ContratanteId;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.CotizacionId;
import com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.entity.CotizacionEntity;
import com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.mapper.CotizacionMapper;
import com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.repository.CotizacionRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CotizacionPersitenceAdapter implements CotizacionPersistencePort {

    private final CotizacionRepository cotizacionRepository;
    private final CotizacionMapper cotizacionMapper;

    public CotizacionPersitenceAdapter(CotizacionRepository cotizacionRepository, CotizacionMapper cotizacionMapper) {
        this.cotizacionRepository = cotizacionRepository;
        this.cotizacionMapper = cotizacionMapper;
    }

    @Override
    public Cotizacion save(Cotizacion cotizacion) {
        CotizacionEntity entity = cotizacionMapper.toEntity(cotizacion);
        CotizacionEntity saved = cotizacionRepository.save(entity);
        return new CotizacionMapper().toDomain(saved);
    }

    @Override
    public Cotizacion update(Cotizacion cotizacion) {
        return null;
    }

    @Override
    public Cotizacion findById(CotizacionId id) {
        return null;
    }

    @Override
    public Cotizacion findByContratanteId(ContratanteId contratanteId) {
        return null;
    }

    @Override
    public void delete(Cotizacion cotizacion) {

    }

    @Override
    public Boolean existsById(CotizacionId id) {
        return null;
    }

    @Override
    public List<Cotizacion> findAll() {
        return CotizacionMapper.toDomainList(
                cotizacionRepository.findAll());
    }
}
