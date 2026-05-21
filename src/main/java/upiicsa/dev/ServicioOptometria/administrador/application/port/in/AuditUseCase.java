package upiicsa.dev.ServicioOptometria.administrador.application.port.in;

import upiicsa.dev.ServicioOptometria.administrador.domain.model.ActorContext;

import java.time.LocalDateTime;
import java.util.List;

public interface AuditUseCase {
    List<AuditEntry> list(ActorContext actor);

    record AuditEntry(Integer id, Integer subjectId, String tableName, Integer recordId, String action, String oldData, String newData, String ip, LocalDateTime date) {
    }
}
