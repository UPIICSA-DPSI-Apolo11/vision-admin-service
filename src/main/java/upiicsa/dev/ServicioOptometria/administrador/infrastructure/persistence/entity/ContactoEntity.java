package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Contacto")
public class ContactoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Contacto")
    public Integer id;

    @Column(name = "ID_Sujeto")
    public Integer idSujeto;

    @Column(name = "Correo", length = 150)
    public String correo;

    @Column(name = "Telefono_Celular", length = 20)
    public String telefonoCelular;

    @Column(name = "Creado_Por", length = 100)
    public String creadoPor;

    @Column(name = "Fecha_Creacion")
    public LocalDateTime fechaCreacion;

    @Column(name = "Modificado_Por", length = 100)
    public String modificadoPor;

    @Column(name = "Fecha_Modificacion")
    public LocalDateTime fechaModificacion;
}
