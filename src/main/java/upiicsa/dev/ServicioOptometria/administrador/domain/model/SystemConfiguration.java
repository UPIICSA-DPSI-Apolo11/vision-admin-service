package upiicsa.dev.ServicioOptometria.administrador.domain.model;

import java.util.Map;

public record SystemConfiguration(
        Map<String, String> facturacion,
        Map<String, String> plantillasCorreo,
        Map<String, String> horariosAtencion,
        Map<String, String> respaldos
) {
}
