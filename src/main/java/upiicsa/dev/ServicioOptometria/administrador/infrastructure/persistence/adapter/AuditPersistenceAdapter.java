package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.adapter;

import org.springframework.stereotype.Component;
import upiicsa.dev.ServicioOptometria.administrador.application.port.in.AuditUseCase;
import upiicsa.dev.ServicioOptometria.administrador.application.port.out.AuditPort;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.ActorContext;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity.LogAuditoriaEntity;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.repository.LogAuditoriaJpaRepository;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class AuditPersistenceAdapter implements AuditPort {
    private final LogAuditoriaJpaRepository repository;

    public AuditPersistenceAdapter(LogAuditoriaJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public void record(ActorContext actor, String tableName, Integer recordId, String action, String oldData, String newData) {
        LogAuditoriaEntity log = new LogAuditoriaEntity();
        log.idSujeto = actor == null ? null : actor.subjectId();
        log.tablaAfectada = tableName;
        log.registroId = recordId;
        log.accion = action;
        log.datosAntiguos = toJson(oldData);
        log.datosNuevos = toJson(newData);
        log.ipOrigen = actor == null ? null : actor.sourceIp();
        log.fecha = LocalDateTime.now();
        repository.save(log);
    }

    @Override
    public List<AuditUseCase.AuditEntry> findAll() {
        return repository.findAllByOrderByFechaDesc().stream()
                .map(log -> new AuditUseCase.AuditEntry(log.id, log.idSujeto, log.tablaAfectada, log.registroId, log.accion, log.datosAntiguos, log.datosNuevos, log.ipOrigen, log.fecha))
                .toList();
    }

    private String toJson(String value) {
        if (value == null) {
            return null;
        }
        return "{\"value\":\"" + value.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", " ") + "\"}";
    }
}
