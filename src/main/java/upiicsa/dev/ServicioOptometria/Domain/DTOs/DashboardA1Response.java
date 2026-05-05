package upiicsa.dev.ServicioOptometria.Domain.DTOs;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class DashboardA1Response {
    
    private String fechaActual;
    private String sucursal;
    private String ultimaActualizacion;
    private String rol;

    private MetricasVentasResponse metricasVentas;
}
