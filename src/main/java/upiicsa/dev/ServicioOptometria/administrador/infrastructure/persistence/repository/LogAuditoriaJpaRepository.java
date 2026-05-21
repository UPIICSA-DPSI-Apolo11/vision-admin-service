package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity.LogAuditoriaEntity;

import java.util.List;

public interface LogAuditoriaJpaRepository extends JpaRepository<LogAuditoriaEntity, Integer> {
    List<LogAuditoriaEntity> findAllByOrderByFechaDesc();
}
