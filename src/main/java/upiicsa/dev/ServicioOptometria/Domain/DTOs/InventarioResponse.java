package upiicsa.dev.ServicioOptometria.Domain.DTOs;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class InventarioResponse {

    private Integer idProducto;
    private String nombreProducto;
    private Integer stockActual;
    private String ubicacion;
}
