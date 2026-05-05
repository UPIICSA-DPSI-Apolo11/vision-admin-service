package upiicsa.dev.ServicioOptometria.Domain.Models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Contacto")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Contacto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idContacto;

    @ManyToOne
    @JoinColumn(name = "id_sujeto")
    private Sujeto sujeto;

    private String correo;
    private String telefonoCelular;

    private String creadoPor;
    private LocalDateTime fechaCreacion;
    private String modificadoPor;
    private LocalDateTime fechaModificacion;
}
