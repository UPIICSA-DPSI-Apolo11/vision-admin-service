package upiicsa.dev.ServicioOptometria.Domain.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upiicsa.dev.ServicioOptometria.Domain.Models.PerfilLaboral;
import upiicsa.dev.ServicioOptometria.Domain.Models.Sujeto;
import java.util.Optional;
import java.util.List;

@Repository
public interface PerfilLaboralRepository extends JpaRepository<PerfilLaboral, Integer> {

    Optional<PerfilLaboral> findBySujeto(Sujeto sujeto);

    List<PerfilLaboral> findByIdRol(Integer idRol);

    List<PerfilLaboral> findByIdSucursal(Integer idSucursal);

    List<PerfilLaboral> findByIdSucursalAndIdRolIn(Integer idSucursal, List<Integer> roles);

    boolean existsByMatricula(String matricula);
}
