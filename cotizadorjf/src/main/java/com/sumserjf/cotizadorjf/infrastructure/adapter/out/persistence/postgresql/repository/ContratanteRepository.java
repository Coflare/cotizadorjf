package com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.repository;

import com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.entity.ContratanteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContratanteRepository extends JpaRepository<ContratanteEntity,String> {
    ContratanteEntity findCotizacionById(String id);
}
