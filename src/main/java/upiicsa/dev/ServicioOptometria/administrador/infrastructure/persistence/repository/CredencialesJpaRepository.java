package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity.CredencialesEntity;

import java.util.Optional;

public interface CredencialesJpaRepository extends JpaRepository<CredencialesEntity, Integer> {
    Optional<CredencialesEntity> findByIdSujeto(Integer idSujeto);

    boolean existsByUsername(String username);

    boolean existsByUsernameAndIdSujetoNot(String username, Integer idSujeto);
}
