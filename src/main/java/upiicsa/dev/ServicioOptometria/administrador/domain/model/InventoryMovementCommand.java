package upiicsa.dev.ServicioOptometria.administrador.domain.model;

public record InventoryMovementCommand(
        Integer idInventario,
        String tipoMovimiento,
        Integer cantidad,
        String motivo,
        String referenciaExterna
) {
}
