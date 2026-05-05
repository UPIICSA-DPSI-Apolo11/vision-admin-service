package upiicsa.dev.ServicioOptometria.Domain.Services;

import org.springframework.stereotype.Service;
import upiicsa.dev.ServicioOptometria.Domain.Models.Inventario;
import upiicsa.dev.ServicioOptometria.Domain.Repositories.InventarioRepository;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class InventarioServiceImpl implements InventarioService {

    private final InventarioRepository inventarioRepository;

    // Stock mínimo para alertas
    private static final int STOCK_MINIMO = 5;

    public InventarioServiceImpl(InventarioRepository inventarioRepository) {
        this.inventarioRepository = inventarioRepository;
    }

    // =====================================================
    // OBTENER EL INVENTARIO
    // =====================================================
    @Override
    public List<Inventario> obtenerInventario() {
        return inventarioRepository.findAll();
    }

    // =====================================================
    // OBTENER POR ID
    // =====================================================
    @Override
    public Inventario obtenerPorId(Integer id) {
        return inventarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inventario no encontrado"));
    }

    // =====================================================
    // CREAR INVENTARIO
    // =====================================================
    @Override
    public Inventario crearInventario(Inventario inventario) {

        inventario.setFechaCreacion(LocalDateTime.now());
        inventario.setEstatus(calcularEstatus(inventario.getStockActual()));

        return inventarioRepository.save(inventario);
    }

    // =====================================================
    // ACTUALIZAR INVENTARIO
    // =====================================================
    @Override
    public Inventario actualizarInventario(Integer id, Inventario inventario) {

        Inventario existente = obtenerPorId(id);

        existente.setStockActual(inventario.getStockActual());
        existente.setUbicacion(inventario.getUbicacion());
        existente.setModificadoPor(inventario.getModificadoPor());
        existente.setFechaModificacion(LocalDateTime.now());

        // 🔥 Recalcular estatus automáticamente
        existente.setEstatus(calcularEstatus(existente.getStockActual()));

        return inventarioRepository.save(existente);
    }

    // =====================================================
    // ELIMINAR INVENTARIO
    // =====================================================
    @Override
    public void eliminarInventario(Integer id) {

        if (!inventarioRepository.existsById(id)) {
            throw new RuntimeException("Inventario no encontrado");
        }

        inventarioRepository.deleteById(id);
    }

    // =====================================================
    // ALERTAS DE INVENTARIO
    // =====================================================
    @Override
    public List<Inventario> obtenerAlertas() {
        return inventarioRepository.findByStockActualLessThan(STOCK_MINIMO);
    }

    // =====================================================
    // LÓGICA DE NEGOCIO (IMPORTANTE)
    // =====================================================
    private Integer calcularEstatus(Integer stock) {

        if (stock == null || stock == 0) {
            return 0; // AGOTADO
        } else if (stock <= STOCK_MINIMO) {
            return 2; // BAJO
        } else {
            return 1; // DISPONIBLE
        }
    }
}
