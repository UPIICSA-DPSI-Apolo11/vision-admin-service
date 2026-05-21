package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Perfil_Laboral")
public class PerfilLaboralEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Perfil")
    public Integer id;

    @Column(name = "ID_Sujeto", unique = true)
    public Integer idSujeto;

    @Column(name = "Matricula", length = 20, unique = true)
    public String matricula;

    @Column(name = "ID_Rol")
    public Integer idRol;

    @Column(name = "ID_Sucursal")
    public Integer idSucursal;

    @Column(name = "Fecha_Ingreso")
    public LocalDate fechaIngreso;

    @Column(name = "Creado_Por", length = 100)
    public String creadoPor;

    @Column(name = "Fecha_Creacion")
    public LocalDateTime fechaCreacion;

    @Column(name = "Modificado_Por", length = 100)
    public String modificadoPor;

    @Column(name = "Fecha_Modificacion")
    public LocalDateTime fechaModificacion;
}
