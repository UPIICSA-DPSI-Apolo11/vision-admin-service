package upiicsa.dev.ServicioOptometria.Domain.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upiicsa.dev.ServicioOptometria.Domain.Models.Credenciales;
import upiicsa.dev.ServicioOptometria.Domain.Models.Sujeto;
import java.util.Optional;

@Repository
public interface CredencialesRepository extends JpaRepository<Credenciales, Integer> {

    Optional<Credenciales> findByUsername(String username);

    Optional<Credenciales> findBySujeto(Sujeto sujeto);

    boolean existsByUsername(String username);
}
