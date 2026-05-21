package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.adapter;

import org.springframework.stereotype.Component;
import upiicsa.dev.ServicioOptometria.administrador.application.port.out.InventoryPort;
import upiicsa.dev.ServicioOptometria.administrador.domain.exception.BusinessRuleException;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.InventoryItem;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.InventoryMovementCommand;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity.*;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.repository.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Component
public class InventoryPersistenceAdapter implements InventoryPort {
    private final InventarioJpaRepository inventarioRepository;
    private final ProductoJpaRepository productoRepository;
    private final MovimientoInventarioJpaRepository movimientoRepository;

    public InventoryPersistenceAdapter(InventarioJpaRepository inventarioRepository, ProductoJpaRepository productoRepository,
                                       MovimientoInventarioJpaRepository movimientoRepository) {
        this.inventarioRepository = inventarioRepository;
        this.productoRepository = productoRepository;
        this.movimientoRepository = movimientoRepository;
    }

    @Override
    public List<InventoryItem> findAll() {
        return inventarioRepository.findAll().stream().map(this::map).toList();
    }

    @Override
    public Optional<InventoryItem> findById(Integer idInventario) {
        return inventarioRepository.findById(idInventario).map(this::map);
    }

    @Override
    public InventoryItem registerMovement(InventoryMovementCommand command, Integer actorSubjectId) {
        InventarioEntity inventario = inventarioRepository.findById(command.idInventario()).orElseThrow();
        int stock = inventario.stockActual == null ? 0 : inventario.stockActual;
        int cantidad = command.cantidad() == null ? 0 : command.cantidad();
        int nuevoStock = switch (command.tipoMovimiento().toUpperCase()) {
            case "ENTRADA" -> stock + cantidad;
            case "SALIDA", "VENTA", "MERMA" -> stock - cantidad;
            case "AJUSTE" -> cantidad;
            default -> throw new BusinessRuleException("Tipo de movimiento invalido");
        };
        if (nuevoStock < 0) {
            throw new BusinessRuleException("Stock insuficiente");
        }
        inventario.stockActual = nuevoStock;
        inventario.fechaModificacion = LocalDateTime.now();
        inventario.modificadoPor = String.valueOf(actorSubjectId);
        inventarioRepository.save(inventario);

        MovimientoInventarioEntity movimiento = new MovimientoInventarioEntity();
        movimiento.idInventario = inventario.id;
        movimiento.idSujeto = actorSubjectId;
        movimiento.tipoMovimiento = command.tipoMovimiento().toUpperCase();
        movimiento.cantidad = cantidad;
        movimiento.motivo = command.motivo();
        movimiento.referenciaExterna = command.referenciaExterna();
        movimiento.fechaMovimiento = LocalDateTime.now();
        movimientoRepository.save(movimiento);
        return map(inventario);
    }

    @Override
    public long countMovements(LocalDate from, LocalDate to) {
        return movimientoRepository.countBetween(from.atStartOfDay(), LocalDateTime.of(to, LocalTime.MAX));
    }

    private InventoryItem map(InventarioEntity inv) {
        ProductoEntity producto = productoRepository.findById(inv.idProducto).orElse(null);
        int stock = inv.stockActual == null ? 0 : inv.stockActual;
        int minimo = inv.stockMinimo == null ? 0 : inv.stockMinimo;
        String estado = stock <= 0 ? "CRITICO" : stock <= minimo ? "BAJO" : "NORMAL";
        return new InventoryItem(
                inv.id,
                inv.idProducto,
                producto == null ? null : producto.codigoFolio,
                producto == null ? null : producto.nombreModelo,
                producto == null ? null : producto.marca,
                producto == null ? null : producto.categoria,
                producto == null ? null : producto.precioVenta,
                stock,
                minimo,
                inv.ubicacion,
                estado
        );
    }
}
