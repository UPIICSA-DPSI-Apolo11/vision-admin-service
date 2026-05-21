package upiicsa.dev.ServicioOptometria.administrador.infrastructure.web.dto;

import upiicsa.dev.ServicioOptometria.administrador.domain.model.InventoryMovementCommand;

public record InventoryMovementRequest(
        Integer idInventario,
        String tipoMovimiento,
        Integer cantidad,
        String motivo,
        String referenciaExterna
) {
    public InventoryMovementCommand toCommand() {
        return new InventoryMovementCommand(idInventario, tipoMovimiento, cantidad, motivo, referenciaExterna);
    }
}
