package upiicsa.dev.ServicioOptometria.administrador.application.port.in;

import upiicsa.dev.ServicioOptometria.administrador.domain.model.ActorContext;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.InventoryItem;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.InventoryMovementCommand;

import java.util.List;

public interface ManageInventoryUseCase {
    List<InventoryItem> list(ActorContext actor);

    InventoryItem registerMovement(ActorContext actor, InventoryMovementCommand command);
}
