package com.sumserjf.cotizadorjf.domain.port.in.empleado;

import com.sumserjf.cotizadorjf.domain.entities.Empleado;

import java.time.Instant;

public interface CreateEmpleadoUseCase {

    Empleado execute(CreateEmpleadoCommand command);

    record CreateEmpleadoCommand(String nombre, String apellido, String imagen, String tipoDocumento, String documento, int edad) {
        public CreateEmpleadoCommand {
            if (nombre == null || nombre.isEmpty()) {
                throw new IllegalArgumentException("nombre is null or empty");
            }
            if (apellido == null || apellido.isEmpty()) {
                throw new IllegalArgumentException("apellido is null or empty");
            }
            if (imagen == null || imagen.isEmpty()) {
                throw new IllegalArgumentException("imagen is null or empty");
            }
            if (tipoDocumento == null || tipoDocumento.isEmpty()) {
                throw new IllegalArgumentException("tipoDocumento is null or empty");
            }
            if (documento == null || documento.isEmpty()) {
                throw new IllegalArgumentException("documento is null or empty");
            }
            if (edad < 0 || edad > 100) {
                throw new IllegalArgumentException("edad is null or empty");
            }
        }
    }
}
