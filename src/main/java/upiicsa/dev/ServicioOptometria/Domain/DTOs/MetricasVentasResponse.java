package upiicsa.dev.ServicioOptometria.Domain.DTOs;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class MetricasVentasResponse {
    
    private Double totalVentas;
    private Double porcentajeCambio;
    private Double metaCumplida;
}
