package upiicsa.dev.ServicioOptometria.administrador.application.port.in;

import upiicsa.dev.ServicioOptometria.administrador.domain.model.ActorContext;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.SystemConfiguration;

public interface SystemConfigurationUseCase {
    SystemConfiguration get(ActorContext actor);

    SystemConfiguration update(ActorContext actor, SystemConfiguration configuration);
}
