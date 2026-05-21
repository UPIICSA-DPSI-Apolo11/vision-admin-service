package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity.MovimientoInventarioEntity;

import java.time.LocalDateTime;

public interface MovimientoInventarioJpaRepository extends JpaRepository<MovimientoInventarioEntity, Integer> {
    @Query("select count(m) from MovimientoInventarioEntity m where m.fechaMovimiento between :from and :to")
    long countBetween(LocalDateTime from, LocalDateTime to);
}
