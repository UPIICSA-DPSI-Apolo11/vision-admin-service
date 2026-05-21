package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.adapter;

import org.springframework.stereotype.Component;
import upiicsa.dev.ServicioOptometria.administrador.application.port.out.SystemConfigurationPort;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.SystemConfiguration;

import java.util.LinkedHashMap;
import java.util.Map;

@Component
public class InMemorySystemConfigurationAdapter implements SystemConfigurationPort {
    private SystemConfiguration configuration = new SystemConfiguration(
            new LinkedHashMap<>(Map.of("rfcEmisor", "", "serieFactura", "A")),
            new LinkedHashMap<>(Map.of("bienvenida", "Plantilla de bienvenida", "recordatorio", "Plantilla de recordatorio")),
            new LinkedHashMap<>(Map.of("lunesViernes", "09:00-18:00", "sabado", "09:00-14:00")),
            new LinkedHashMap<>(Map.of("frecuencia", "DIARIA", "retencionDias", "30"))
    );

    @Override
    public SystemConfiguration get() {
        return configuration;
    }

    @Override
    public SystemConfiguration save(SystemConfiguration configuration) {
        this.configuration = configuration;
        return this.configuration;
    }
}
