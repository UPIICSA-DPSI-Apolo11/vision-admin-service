package upiicsa.dev.ServicioOptometria.Domain.Models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Perfil_Laboral")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PerfilLaboral {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPerfil;

    @OneToOne
    @JoinColumn(name = "id_sujeto", nullable = false, unique = true)
    private Sujeto sujeto;

    @Column(unique = true)
    private String matricula;

    private Integer idRol;
    private Integer idSucursal;
    private LocalDate fechaIngreso;

    private String creadoPor;
    private LocalDateTime fechaCreacion;
    private String modificadoPor;
    private LocalDateTime fechaModificacion;
}
