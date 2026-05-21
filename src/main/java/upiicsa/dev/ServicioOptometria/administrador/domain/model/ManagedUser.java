package upiicsa.dev.ServicioOptometria.administrador.domain.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ManagedUser(
        Integer id,
        String nombre,
        String apellidoPaterno,
        String apellidoMaterno,
        String curp,
        LocalDate fechaNacimiento,
        String genero,
        Integer idEstatus,
        String matricula,
        AdminRole role,
        Integer idSucursal,
        LocalDate fechaIngreso,
        String username,
        String correo,
        String telefono,
        LocalDateTime fechaCreacion,
        LocalDateTime fechaModificacion
) {
    public UserCategory category() {
        return UserCategory.fromRole(role);
    }
}
