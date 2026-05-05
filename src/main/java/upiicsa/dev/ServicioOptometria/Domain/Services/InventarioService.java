package upiicsa.dev.ServicioOptometria.Domain.Services;

import upiicsa.dev.ServicioOptometria.Domain.Models.Inventario;
import java.util.List;


public interface InventarioService {

    List<Inventario> obtenerInventario();

    Inventario obtenerPorId(Integer id);

    Inventario crearInventario(Inventario inventario);

    Inventario actualizarInventario(Integer id, Inventario inventario);

    void eliminarInventario(Integer id);

    List<Inventario> obtenerAlertas(); // stock bajo

}
