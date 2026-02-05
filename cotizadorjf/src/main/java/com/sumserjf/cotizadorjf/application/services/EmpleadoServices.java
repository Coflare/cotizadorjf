package com.sumserjf.cotizadorjf.application.services;

import com.sumserjf.cotizadorjf.domain.entities.Cotizacion;
import com.sumserjf.cotizadorjf.domain.entities.Empleado;
import com.sumserjf.cotizadorjf.domain.port.in.empleado.CreateEmpleadoUseCase;
import com.sumserjf.cotizadorjf.domain.port.in.empleado.GetEmpleadoUseCase;
import com.sumserjf.cotizadorjf.domain.port.out.EmpleadoPersistencePort;
import com.sumserjf.cotizadorjf.domain.valueobjects.Codigo;
import com.sumserjf.cotizadorjf.domain.valueobjects.Image;
import com.sumserjf.cotizadorjf.domain.valueobjects.Nombre;
import com.sumserjf.cotizadorjf.domain.valueobjects.Ubicacion;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.ContratanteId;
import com.sumserjf.cotizadorjf.domain.valueobjects.id.EmpleadoId;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Date;
import java.util.List;

@Service
public class EmpleadoServices implements CreateEmpleadoUseCase, GetEmpleadoUseCase {

    private final EmpleadoPersistencePort empleadoPersistencePort;

    public EmpleadoServices(EmpleadoPersistencePort empleadoPersistencePort) {
        this.empleadoPersistencePort = empleadoPersistencePort;
    }

    @Override
    public Empleado execute(CreateEmpleadoCommand command) {
        Nombre nombre = Nombre.of(command.nombre());
        Nombre apellido = Nombre.of(command.apellido());
        Image imagen = Image.of(command.imagen());
        String tipoDocumento = command.tipoDocumento();
        String documento = command.documento();
        int edad = command.edad();

        Empleado empleado = Empleado.create(nombre, apellido, imagen, tipoDocumento, documento, edad);
        return empleadoPersistencePort.save(empleado);
    }

    @Override
    public List<Empleado> getEmpleados() {
        return empleadoPersistencePort.findAll();
    }
}
