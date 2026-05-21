package upiicsa.dev.ServicioOptometria.administrador.domain.model;

import java.time.LocalDate;

public record UpdateUserCommand(
        String nombre,
        String apellidoPaterno,
        String apellidoMaterno,
        String curp,
        LocalDate fechaNacimiento,
        String genero,
        String matricula,
        String cedulaProfesional,
        AdminRole role,
        Integer idSucursal,
        LocalDate fechaIngreso,
        String username,
        String password,
        String correo,
        String telefono
) {
    public String effectiveMatricula() {
        return cedulaProfesional != null && !cedulaProfesional.isBlank() ? cedulaProfesional : matricula;
    }
}
