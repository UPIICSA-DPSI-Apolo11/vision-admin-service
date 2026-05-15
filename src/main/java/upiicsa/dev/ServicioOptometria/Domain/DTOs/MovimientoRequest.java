package upiicsa.dev.ServicioOptometria.Domain.DTOs;

import lombok.Data;

@Data
public class MovimientoRequest {

    private Integer idProducto;
    private String tipoMovimiento; // ENTRADA, SALIDA, VENTA, AJUSTE
    private Integer cantidad;
    private String motivo;
    private String realizadoPor;
}
