package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Sujeto")
public class SujetoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Sujeto")
    public Integer id;

    @Column(name = "Nombre", nullable = false, length = 100)
    public String nombre;

    @Column(name = "Apellido_Paterno", nullable = false, length = 100)
    public String apellidoPaterno;

    @Column(name = "Apellido_Materno", length = 100)
    public String apellidoMaterno;

    @Column(name = "CURP", length = 18, unique = true)
    public String curp;

    @Column(name = "Fecha_Nacimiento")
    public LocalDate fechaNacimiento;

    @Column(name = "Genero", length = 1)
    public String genero;

    @Column(name = "ID_Estatus")
    public Integer idEstatus;

    @Column(name = "Creado_Por", length = 100)
    public String creadoPor;

    @Column(name = "Fecha_Creacion")
    public LocalDateTime fechaCreacion;

    @Column(name = "Modificado_Por", length = 100)
    public String modificadoPor;

    @Column(name = "Fecha_Modificacion")
    public LocalDateTime fechaModificacion;
}
