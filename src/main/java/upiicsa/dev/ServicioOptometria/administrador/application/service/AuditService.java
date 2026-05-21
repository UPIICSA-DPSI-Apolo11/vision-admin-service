package upiicsa.dev.ServicioOptometria.administrador.application.service;

import org.springframework.stereotype.Service;
import upiicsa.dev.ServicioOptometria.administrador.application.port.in.AuditUseCase;
import upiicsa.dev.ServicioOptometria.administrador.application.port.out.AuditPort;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.ActorContext;
import upiicsa.dev.ServicioOptometria.administrador.domain.policy.AdminAuthorizationPolicy;

import java.util.List;

@Service
public class AuditService implements AuditUseCase {
    private final AuditPort auditPort;
    private final AdminAuthorizationPolicy policy = new AdminAuthorizationPolicy();

    public AuditService(AuditPort auditPort) {
        this.auditPort = auditPort;
    }

    @Override
    public List<AuditEntry> list(ActorContext actor) {
        policy.requireA1(actor);
        return auditPort.findAll();
    }
}
