package upiicsa.dev.ServicioOptometria.Domain.DTOs;

import lombok.Data;
import java.time.LocalDate;

@Data
public class UsuarioRequest {

    // ==============================
    // SUJETO
    // ==============================
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String curp;
    private LocalDate fechaNacimiento;
    private String genero;

    // ==============================
    // PERFIL LABORAL
    // ==============================
    private String matricula;
    private Integer idRol;
    private Integer idSucursal;
    private LocalDate fechaIngreso;

    // ==============================
    // CREDENCIALES
    // ==============================
    private String username;
    private String password;

    // ==============================
    // CONTACTO
    // ==============================
    private String correo;
    private String telefono;
}
