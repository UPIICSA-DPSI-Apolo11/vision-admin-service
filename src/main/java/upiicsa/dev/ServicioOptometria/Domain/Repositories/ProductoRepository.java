package upiicsa.dev.ServicioOptometria.Domain.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import upiicsa.dev.ServicioOptometria.Domain.Models.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
}