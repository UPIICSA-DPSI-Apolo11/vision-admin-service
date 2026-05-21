package upiicsa.dev.ServicioOptometria.administrador.application.port.out;

import upiicsa.dev.ServicioOptometria.administrador.application.port.in.AuditUseCase;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.ActorContext;

import java.util.List;

public interface AuditPort {
    void record(ActorContext actor, String tableName, Integer recordId, String action, String oldData, String newData);

    List<AuditUseCase.AuditEntry> findAll();
}
