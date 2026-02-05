package com.sumserjf.cotizadorjf.domain.port.in.empleado;

import com.sumserjf.cotizadorjf.domain.entities.Empleado;

import java.util.List;

public interface GetEmpleadoUseCase {
    List<Empleado> getEmpleados();
}
