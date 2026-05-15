package upiicsa.dev.ServicioOptometria.Domain.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import upiicsa.dev.ServicioOptometria.Domain.Constants.InventarioEstatus;
import upiicsa.dev.ServicioOptometria.Domain.DTOs.*;
import upiicsa.dev.ServicioOptometria.Domain.Models.*;
import upiicsa.dev.ServicioOptometria.Domain.Repositories.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InventarioServiceImpl {

    private final InventarioRepository inventarioRepo;
    private final MovimientoInventarioRepository movimientoRepo;
    private final ProductoRepository productoRepo;

    private static final int STOCK_MINIMO = 5;

    // ============================================
    // OBTENER INVENTARIO
    // ============================================
    public List<InventarioResponse> obtenerInventario() {
        return inventarioRepo.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ============================================
    // ALERTAS DE STOCK BAJO
    // ============================================
    public List<InventarioResponse> obtenerAlertas() {
        return inventarioRepo.findByStockActualLessThan(STOCK_MINIMO)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ============================================
    // REGISTRAR MOVIMIENTO
    // ============================================
    public void registrarMovimiento(MovimientoRequest request) {

        Producto producto = productoRepo.findById(request.getIdProducto())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        Inventario inventario = inventarioRepo
                .findByProducto_IdProducto(producto.getIdProducto())
                .orElseThrow(() -> new RuntimeException("Inventario no encontrado"));

        int stockAntes = inventario.getStockActual();
        int cantidad = request.getCantidad();

        int nuevoStock = calcularNuevoStock(stockAntes, cantidad, request.getTipoMovimiento());

        if (nuevoStock < 0) {
            throw new RuntimeException("Stock insuficiente");
        }

        // Actualizar inventario
        inventario.setStockActual(nuevoStock);
        inventario.setFechaModificacion(LocalDateTime.now());
        inventario.setIdEstatus(calcularEstatus(inventario.getStockActual()));
        inventarioRepo.save(inventario);

        // Registrar movimiento
        MovimientoInventario movimiento = MovimientoInventario.builder()
                .producto(producto)
                .tipoMovimiento(request.getTipoMovimiento())
                .cantidad(cantidad)
                .motivo(request.getMotivo())
                .stockAntes(stockAntes)
                .stockDespues(nuevoStock)
                .realizadoPor(request.getRealizadoPor())
                .fecha(LocalDateTime.now())
                .build();

        movimientoRepo.save(movimiento);
    }

    // ============================================
    // LÓGICA DE STOCK
    // ============================================
    private int calcularNuevoStock(int stock, int cantidad, String tipo) {

        return switch (tipo) {
            case "ENTRADA" -> stock + cantidad;
            case "SALIDA", "VENTA" -> stock - cantidad;
            case "AJUSTE" -> cantidad;
            default -> throw new RuntimeException("Tipo de movimiento inválido");
        };
    }

    private int calcularEstatus(int stockActual) {
        if (stockActual > 0) {
            return InventarioEstatus.DISPONIBLE;
        } else if (stockActual == 0) {
            return InventarioEstatus.AGOTADO;
        } else {
            return InventarioEstatus.EN_TRANSITO; // o algo, pero stock no puede ser negativo
        }
    }

    // ============================================
    // MAPPER
    // ============================================
    private InventarioResponse mapToResponse(Inventario inv) {
        return InventarioResponse.builder()
                .idProducto(inv.getProducto().getIdProducto())
                .nombreProducto(inv.getProducto().getNombreModelo())
                .stockActual(inv.getStockActual())
                .ubicacion(inv.getUbicacion())
                .build();
    }
}
