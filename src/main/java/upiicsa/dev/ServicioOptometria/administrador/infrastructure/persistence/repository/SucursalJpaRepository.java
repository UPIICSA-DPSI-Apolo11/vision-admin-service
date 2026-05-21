package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity.SucursalEntity;

public interface SucursalJpaRepository extends JpaRepository<SucursalEntity, Integer> {
}
