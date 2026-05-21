package upiicsa.dev.ServicioOptometria.administrador.application.service;

import org.springframework.stereotype.Service;
import upiicsa.dev.ServicioOptometria.administrador.application.port.in.SystemConfigurationUseCase;
import upiicsa.dev.ServicioOptometria.administrador.application.port.out.AuditPort;
import upiicsa.dev.ServicioOptometria.administrador.application.port.out.SystemConfigurationPort;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.ActorContext;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.SystemConfiguration;
import upiicsa.dev.ServicioOptometria.administrador.domain.policy.AdminAuthorizationPolicy;

@Service
public class SystemConfigurationService implements SystemConfigurationUseCase {
    private final SystemConfigurationPort configurationPort;
    private final AuditPort auditPort;
    private final AdminAuthorizationPolicy policy = new AdminAuthorizationPolicy();

    public SystemConfigurationService(SystemConfigurationPort configurationPort, AuditPort auditPort) {
        this.configurationPort = configurationPort;
        this.auditPort = auditPort;
    }

    @Override
    public SystemConfiguration get(ActorContext actor) {
        policy.requireA1(actor);
        return configurationPort.get();
    }

    @Override
    public SystemConfiguration update(ActorContext actor, SystemConfiguration configuration) {
        policy.requireA1(actor);
        SystemConfiguration before = configurationPort.get();
        SystemConfiguration after = configurationPort.save(configuration);
        auditPort.record(actor, "Configuracion_Sistema", null, "UPDATE", before.toString(), after.toString());
        return after;
    }
}
