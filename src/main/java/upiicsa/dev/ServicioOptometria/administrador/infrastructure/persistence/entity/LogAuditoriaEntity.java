package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Log_Auditoria")
public class LogAuditoriaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Log")
    public Integer id;

    @Column(name = "ID_Sujeto")
    public Integer idSujeto;

    @Column(name = "Tabla_Afectada", length = 50)
    public String tablaAfectada;

    @Column(name = "Registro_ID")
    public Integer registroId;

    @Column(name = "Accion", length = 20)
    public String accion;

    @Column(name = "Datos_Antiguos", columnDefinition = "json")
    public String datosAntiguos;

    @Column(name = "Datos_Nuevos", columnDefinition = "json")
    public String datosNuevos;

    @Column(name = "IP_Origen", length = 45)
    public String ipOrigen;

    @Column(name = "Fecha")
    public LocalDateTime fecha;
}
