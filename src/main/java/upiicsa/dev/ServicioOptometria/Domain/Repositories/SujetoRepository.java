package upiicsa.dev.ServicioOptometria.Domain.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upiicsa.dev.ServicioOptometria.Domain.Models.Sujeto;
import java.util.Optional;

@Repository
public interface SujetoRepository extends JpaRepository<Sujeto, Integer> {

    Optional<Sujeto> findByCurp(String curp);

    boolean existsByCurp(String curp);
}
