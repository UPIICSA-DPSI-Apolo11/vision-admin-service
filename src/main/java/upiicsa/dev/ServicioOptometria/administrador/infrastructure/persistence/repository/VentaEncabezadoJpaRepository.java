package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity.VentaEncabezadoEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface VentaEncabezadoJpaRepository extends JpaRepository<VentaEncabezadoEntity, Integer> {
    @Query("select coalesce(sum(v.totalVenta), 0) from VentaEncabezadoEntity v where v.fechaCreacion between :from and :to")
    BigDecimal sumBetween(LocalDateTime from, LocalDateTime to);

    @Query("select count(v) from VentaEncabezadoEntity v where v.fechaCreacion between :from and :to")
    long countBetween(LocalDateTime from, LocalDateTime to);

    boolean existsByIdAsesorAndFechaCreacionAfter(Integer idAsesor, LocalDateTime since);

    @Query("""
            select v.idAsesor, coalesce(s.nombre, ''), coalesce(s.apellidoPaterno, ''), coalesce(sum(v.totalVenta), 0), count(v)
            from VentaEncabezadoEntity v
            left join SujetoEntity s on s.id = v.idAsesor
            group by v.idAsesor, s.nombre, s.apellidoPaterno
            order by coalesce(sum(v.totalVenta), 0) desc
            """)
    List<Object[]> rankingAsesores();
}
