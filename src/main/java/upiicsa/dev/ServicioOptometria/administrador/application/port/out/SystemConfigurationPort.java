package upiicsa.dev.ServicioOptometria.administrador.application.port.out;

import upiicsa.dev.ServicioOptometria.administrador.domain.model.SystemConfiguration;

public interface SystemConfigurationPort {
    SystemConfiguration get();

    SystemConfiguration save(SystemConfiguration configuration);
}
