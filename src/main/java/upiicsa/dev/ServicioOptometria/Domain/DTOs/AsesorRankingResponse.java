package upiicsa.dev.ServicioOptometria.Domain.DTOs;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AsesorRankingResponse {

    private String nombre;
    private Double totalVentas;
    private Integer numeroVentas;
}
