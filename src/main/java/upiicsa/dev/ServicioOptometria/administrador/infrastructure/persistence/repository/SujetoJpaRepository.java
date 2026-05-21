package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity.SujetoEntity;

public interface SujetoJpaRepository extends JpaRepository<SujetoEntity, Integer> {
    boolean existsByCurpAndIdNot(String curp, Integer id);

    boolean existsByCurp(String curp);
}
