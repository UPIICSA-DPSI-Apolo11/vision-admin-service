package upiicsa.dev.ServicioOptometria.Domain.Models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // Datos de Sujeto
    @Column(name = "id_sujeto")
    private int idSujeto; 
    
    @Column(nullable = false)
    private String nombre;
    
    @Column(name = "apellido_paterno")
    private String apellidoPaterno;
    
    @Column(name = "apellido_materno")
    private String apellidoMaterno;
    
    @Column(unique = true)
    private String curp;
    
    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;
    
    // Datos de Perfil Laboral
    @Column(unique = true)
    private String matricula;
    
    @Column(name = "id_rol")
    private Integer idRol;
    
    private String rol;
    
    // Datos de Credenciales
    @Column(unique = true, nullable = false)
    private String username;
    
    @Column(nullable = false)
    private String password;
    
    // Datos de Contacto
    @Column(unique = true)
    private String correo;
    
    private String telefono;
    
    // Estado del Usuario
    @Column(name = "activo")
    private boolean activo = true;
}
