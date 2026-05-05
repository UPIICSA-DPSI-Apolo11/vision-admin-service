package upiicsa.dev.ServicioOptometria.Domain.DTOs;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class InventarioResponse {
    
    private Integer idProducto;
    private String nombre;
    private Integer stockActual;
    private String ubicacion;
    private String estatus;
}
