package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity.ContactoEntity;

import java.util.Optional;

public interface ContactoJpaRepository extends JpaRepository<ContactoEntity, Integer> {
    Optional<ContactoEntity> findFirstByIdSujeto(Integer idSujeto);

    boolean existsByCorreoIgnoreCase(String correo);

    boolean existsByCorreoIgnoreCaseAndIdSujetoNot(String correo, Integer idSujeto);
}
