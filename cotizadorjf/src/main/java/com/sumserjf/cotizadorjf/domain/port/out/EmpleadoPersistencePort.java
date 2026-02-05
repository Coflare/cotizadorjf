package com.sumserjf.cotizadorjf.domain.port.out;

import com.sumserjf.cotizadorjf.domain.entities.Contratante;
import com.sumserjf.cotizadorjf.domain.entities.Empleado;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.ContratanteId;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.CotizacionId;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.EmpleadoId;

import java.util.List;

public interface EmpleadoPersistencePort {
    Empleado save(Empleado empleado);
    Empleado update(Empleado empleado);
    Empleado findById(EmpleadoId id);
    void deleteById(EmpleadoId id);
    Boolean existsById(EmpleadoId id);
    List<Empleado> findAll();
}
