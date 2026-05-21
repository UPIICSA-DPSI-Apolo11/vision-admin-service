package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Credenciales")
public class CredencialesEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Credencial")
    public Integer id;

    @Column(name = "ID_Sujeto", unique = true)
    public Integer idSujeto;

    @Column(name = "Username", nullable = false, length = 50, unique = true)
    public String username;

    @Column(name = "Password_Hash", nullable = false, columnDefinition = "TEXT")
    public String passwordHash;

    @Column(name = "Salt", nullable = false, length = 100)
    public String salt;

    @Column(name = "Creado_Por", length = 100)
    public String creadoPor;

    @Column(name = "Fecha_Creacion")
    public LocalDateTime fechaCreacion;

    @Column(name = "Modificado_Por", length = 100)
    public String modificadoPor;

    @Column(name = "Fecha_Modificacion")
    public LocalDateTime fechaModificacion;
}
