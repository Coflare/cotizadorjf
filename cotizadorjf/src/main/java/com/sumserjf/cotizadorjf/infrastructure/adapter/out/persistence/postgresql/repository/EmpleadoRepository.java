package com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.repository;

import com.sumserjf.cotizadorjf.infrastructure.adapter.out.persistence.postgresql.entity.EmpleadoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpleadoRepository extends JpaRepository<EmpleadoEntity, String> {
    EmpleadoEntity findEmpleadoById(String id);
}
