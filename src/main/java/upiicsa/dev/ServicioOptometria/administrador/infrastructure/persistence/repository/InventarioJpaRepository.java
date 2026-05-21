package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity.InventarioEntity;

public interface InventarioJpaRepository extends JpaRepository<InventarioEntity, Integer> {
}
