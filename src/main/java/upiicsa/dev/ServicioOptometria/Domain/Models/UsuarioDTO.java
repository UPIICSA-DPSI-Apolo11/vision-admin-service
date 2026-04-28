package upiicsa.dev.ServicioOptometria.Domain.Models;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDTO {
    // Datos de Sujeto
    private int idSujeto; 
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String curp;
    private LocalDate fechaNacimiento;
    
    // Datos de Perfil Laboral
    private String matricula;
    private Integer idRol;
    private String rol;

    // Datos de Credenciales
    private String username;
    private String password;
    
    // Datos de Contacto
    private String correo;
    private String telefono;

    // Estado del Usuario
    private boolean activo = true;
}
