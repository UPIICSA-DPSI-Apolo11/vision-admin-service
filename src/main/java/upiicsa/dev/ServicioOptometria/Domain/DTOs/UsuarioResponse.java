package upiicsa.dev.ServicioOptometria.Domain.DTOs;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class UsuarioResponse {

    // ==============================
    // IDENTIFICADOR
    // ==============================
    private Integer id;

    // ==============================
    // SUJETO
    // ==============================
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String curp;
    private LocalDate fechaNacimiento;
    private String genero;
    private Integer idEstatus;

    // ==============================
    // PERFIL LABORAL
    // ==============================
    private String matricula;
    private Integer idRol;
    private Integer idSucursal;
    private LocalDate fechaIngreso;

    // ==============================
    // REDENCIALES
    // ==============================
    private String username;

    // ==============================
    // CONTACTO
    // ==============================
    private String correo;
    private String telefono;

    // ==============================
    // AUDITORÍA
    // ==============================
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;
}
