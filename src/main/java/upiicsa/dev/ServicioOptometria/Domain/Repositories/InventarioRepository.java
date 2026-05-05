package upiicsa.dev.ServicioOptometria.Domain.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upiicsa.dev.ServicioOptometria.Domain.Models.Inventario;
import java.util.List;

@Repository
public interface InventarioRepository extends JpaRepository<Inventario, Integer> {

    // Buscar por producto
    List<Inventario> findByIdProducto(Integer idProducto);

    // Buscar por estatus (Disponible, Agotado, etc.)
    List<Inventario> findByEstatus(Integer estatus);

    // Buscar stock bajo (útil para alertas)
    List<Inventario> findByStockActualLessThan(Integer stock);

}
