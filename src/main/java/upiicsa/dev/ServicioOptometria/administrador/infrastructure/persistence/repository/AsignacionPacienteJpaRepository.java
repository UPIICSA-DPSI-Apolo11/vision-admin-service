package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity.AsignacionPacienteEntity;

public interface AsignacionPacienteJpaRepository extends JpaRepository<AsignacionPacienteEntity, Integer> {
    boolean existsByIdOptometristaAndEstadoAsignacionIgnoreCase(Integer idOptometrista, String estadoAsignacion);
}
