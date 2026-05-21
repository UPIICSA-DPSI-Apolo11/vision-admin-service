package upiicsa.dev.ServicioOptometria.administrador.infrastructure.web.dto;

import upiicsa.dev.ServicioOptometria.administrador.domain.model.*;

import java.time.LocalDate;

public record UserRequest(
        String nombre,
        String apellidoPaterno,
        String apellidoMaterno,
        String curp,
        LocalDate fechaNacimiento,
        String genero,
        String matricula,
        String cedulaProfesional,
        Integer idRol,
        Integer idSucursal,
        LocalDate fechaIngreso,
        String username,
        String password,
        String correo,
        String telefono
) {
    public CreateUserCommand toCreateCommand() {
        return new CreateUserCommand(nombre, apellidoPaterno, apellidoMaterno, curp, fechaNacimiento, genero, matricula, cedulaProfesional,
                AdminRole.fromId(idRol), idSucursal, fechaIngreso, username, password, correo, telefono);
    }

    public UpdateUserCommand toUpdateCommand() {
        return new UpdateUserCommand(nombre, apellidoPaterno, apellidoMaterno, curp, fechaNacimiento, genero, matricula, cedulaProfesional,
                idRol == null ? null : AdminRole.fromId(idRol), idSucursal, fechaIngreso, username, password, correo, telefono);
    }
}
