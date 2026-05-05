package upiicsa.dev.ServicioOptometria.Domain.Models;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class MetricasVentas {
    
    private Double totalVentas;
    private Double porcentajeCambio;
    private Double metaCumplida;

    public MetricasVentas() {}
}
