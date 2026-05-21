package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity.PerfilLaboralEntity;

import java.util.List;
import java.util.Optional;

public interface PerfilLaboralJpaRepository extends JpaRepository<PerfilLaboralEntity, Integer> {
    Optional<PerfilLaboralEntity> findByIdSujeto(Integer idSujeto);

    List<PerfilLaboralEntity> findByIdRolInAndIdSucursal(List<Integer> roles, Integer idSucursal);

    boolean existsByMatricula(String matricula);

    boolean existsByMatriculaAndIdSujetoNot(String matricula, Integer idSujeto);

    @Query("select count(p) from PerfilLaboralEntity p join SujetoEntity s on s.id = p.idSujeto where p.idRol = 1 and coalesce(s.idEstatus, 1) = 1")
    long countActiveA1();
}
