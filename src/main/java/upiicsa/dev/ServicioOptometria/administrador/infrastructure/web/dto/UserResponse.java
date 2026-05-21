package upiicsa.dev.ServicioOptometria.administrador.infrastructure.web.dto;

import upiicsa.dev.ServicioOptometria.administrador.domain.model.ManagedUser;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record UserResponse(
        Integer id,
        String nombre,
        String apellidoPaterno,
        String apellidoMaterno,
        String curp,
        LocalDate fechaNacimiento,
        String genero,
        Integer idEstatus,
        String matricula,
        String cedulaProfesional,
        Integer idRol,
        String rol,
        Integer idSucursal,
        LocalDate fechaIngreso,
        String username,
        String correo,
        String telefono,
        LocalDateTime fechaCreacion,
        LocalDateTime fechaModificacion
) {
    public static UserResponse from(ManagedUser user) {
        String cedula = user.role().name().equals("OPTOMETRISTA") ? user.matricula() : null;
        return new UserResponse(user.id(), user.nombre(), user.apellidoPaterno(), user.apellidoMaterno(), user.curp(), user.fechaNacimiento(),
                user.genero(), user.idEstatus(), user.matricula(), cedula, user.role().id(), user.role().label(), user.idSucursal(),
                user.fechaIngreso(), user.username(), user.correo(), user.telefono(), user.fechaCreacion(), user.fechaModificacion());
    }
}
