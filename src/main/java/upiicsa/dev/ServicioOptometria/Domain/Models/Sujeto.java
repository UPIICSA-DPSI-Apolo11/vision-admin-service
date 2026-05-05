package upiicsa.dev.ServicioOptometria.Domain.Models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Sujeto")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sujeto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idSujeto;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String apellidoPaterno;

    private String apellidoMaterno;

    @Column(unique = true, length = 18)
    private String curp;

    private LocalDate fechaNacimiento;
    private String genero;
    private Integer idEstatus;

    private String creadoPor;
    private LocalDateTime fechaCreacion;
    private String modificadoPor;
    private LocalDateTime fechaModificacion;

    // RELACIONES

    @OneToOne(mappedBy = "sujeto", cascade = CascadeType.ALL)
    private PerfilLaboral perfilLaboral;

    @OneToOne(mappedBy = "sujeto", cascade = CascadeType.ALL)
    private Credenciales credenciales;

    @OneToOne(mappedBy = "sujeto", cascade = CascadeType.ALL)
    private Contacto contacto;
}
