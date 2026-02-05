package com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.repository;

import com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.entity.CotizacionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CotizacionRepository extends JpaRepository<CotizacionEntity, String> {
    CotizacionEntity findContratanteById(String id);
}
