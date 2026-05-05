package upiicsa.dev.ServicioOptometria.Domain.DTOs;

import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class DashboardA2Response {
    
    private String fechaActual;
    private String sucursal;
    private String ultimaActualizacion;
    private String rol;

    private List<InventarioResponse> inventario;
    private List<AsesorRankingResponse> topAsesores;
    private List<String> accesos;
}
