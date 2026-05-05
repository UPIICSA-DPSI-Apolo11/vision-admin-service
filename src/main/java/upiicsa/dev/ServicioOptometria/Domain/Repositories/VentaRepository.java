package upiicsa.dev.ServicioOptometria.Domain.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import upiicsa.dev.ServicioOptometria.Domain.Models.Venta;

import java.util.List;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Integer> {

    // Total de ventas por rango (simplificado)
    @Query("SELECT SUM(v.total) FROM Venta v")
    Double getTotalVentas();

    // Top asesores
    @Query("""
        SELECT v.nombreAsesor, SUM(v.total) as totalVentas, COUNT(v) as numeroVentas
        FROM Venta v
        GROUP BY v.nombreAsesor
        ORDER BY totalVentas DESC
    """)
    List<Object[]> getTopAsesores();

}
