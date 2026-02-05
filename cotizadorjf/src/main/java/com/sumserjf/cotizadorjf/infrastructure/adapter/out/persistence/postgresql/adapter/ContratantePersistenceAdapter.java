package com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.adapter;

import com.sumserjf.cotizadorjf.domain.entities.Contratante;
import com.sumserjf.cotizadorjf.domain.port.out.ContratantePersistencePort;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.ContratanteId;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.CotizacionId;
import com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.entity.ContratanteEntity;
import com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.mapper.ContratanteMapper;
import com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.repository.ContratanteRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ContratantePersistenceAdapter implements ContratantePersistencePort {

    private final ContratanteMapper contratanteMapper;
    private final ContratanteRepository contratanteRepository;

    public ContratantePersistenceAdapter(ContratanteMapper contratanteMapper, ContratanteRepository contratanteRepository) {
        this.contratanteMapper = contratanteMapper;
        this.contratanteRepository = contratanteRepository;
    }

    @Override
    public Contratante save(Contratante contratante) {
        ContratanteEntity entity = contratanteMapper.toEntity(contratante);
        ContratanteEntity saved = contratanteRepository.save(entity);
        return new ContratanteMapper().toDomain(saved);
    }

    @Override
    public Contratante update(Contratante contratante) {
        return null;
    }

    @Override
    public Contratante findById(ContratanteId id) {
        return null;
    }

    @Override
    public Contratante findByCotizacionId(CotizacionId cotizacionId) {
        return null;
    }

    @Override
    public void deleteById(ContratanteId id) {

    }

    @Override
    public Boolean existsById(ContratanteId id) {
        return null;
    }

    @Override
    public List<Contratante> findAll() {
        return contratanteMapper.toDomainList(contratanteRepository.findAll());
    }
}
