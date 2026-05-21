package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Asignacion_Paciente")
public class AsignacionPacienteEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Asignacion")
    public Integer id;

    @Column(name = "ID_Optometrista")
    public Integer idOptometrista;

    @Column(name = "Estado_Asignacion", length = 20)
    public String estadoAsignacion;
}
