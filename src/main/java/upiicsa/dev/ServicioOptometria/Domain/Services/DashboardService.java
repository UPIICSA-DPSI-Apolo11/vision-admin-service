package upiicsa.dev.ServicioOptometria.Domain.Services;

import java.util.Map;

public interface DashboardService {
    
    Map<String, Object> obtenerDashboardA1();

    Map<String, Object> obtenerDashboardA2();

    Map<String, Object> obtenerMetricasVentas(String rango);
}
