package upiicsa.dev.ServicioOptometria.administrador.application.port.out;

import upiicsa.dev.ServicioOptometria.administrador.domain.model.InventoryItem;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.InventoryMovementCommand;

import java.util.List;
import java.util.Optional;

public interface InventoryPort {
    List<InventoryItem> findAll();

    Optional<InventoryItem> findById(Integer idInventario);

    InventoryItem registerMovement(InventoryMovementCommand command, Integer actorSubjectId);

    long countMovements(java.time.LocalDate from, java.time.LocalDate to);
}
