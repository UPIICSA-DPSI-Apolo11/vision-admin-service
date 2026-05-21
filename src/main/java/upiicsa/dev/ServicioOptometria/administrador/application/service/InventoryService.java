package upiicsa.dev.ServicioOptometria.administrador.application.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import upiicsa.dev.ServicioOptometria.administrador.application.port.in.ManageInventoryUseCase;
import upiicsa.dev.ServicioOptometria.administrador.application.port.out.AuditPort;
import upiicsa.dev.ServicioOptometria.administrador.application.port.out.InventoryPort;
import upiicsa.dev.ServicioOptometria.administrador.domain.exception.NotFoundException;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.ActorContext;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.InventoryItem;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.InventoryMovementCommand;
import upiicsa.dev.ServicioOptometria.administrador.domain.policy.AdminAuthorizationPolicy;

import java.util.List;

@Service
public class InventoryService implements ManageInventoryUseCase {
    private final InventoryPort inventoryPort;
    private final AuditPort auditPort;
    private final AdminAuthorizationPolicy policy = new AdminAuthorizationPolicy();

    public InventoryService(InventoryPort inventoryPort, AuditPort auditPort) {
        this.inventoryPort = inventoryPort;
        this.auditPort = auditPort;
    }

    @Override
    public List<InventoryItem> list(ActorContext actor) {
        policy.requireAdministrator(actor);
        return inventoryPort.findAll();
    }

    @Override
    @Transactional
    public InventoryItem registerMovement(ActorContext actor, InventoryMovementCommand command) {
        policy.requireAdministrator(actor);
        InventoryItem before = inventoryPort.findById(command.idInventario()).orElseThrow(() -> new NotFoundException("Inventario no encontrado"));
        InventoryItem after = inventoryPort.registerMovement(command, actor.subjectId());
        auditPort.record(actor, "Inventario", command.idInventario(), "UPDATE", before.toString(), after.toString());
        return after;
    }
}
