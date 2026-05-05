package upiicsa.dev.ServicioOptometria.Domain.Models;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AsesorRanking {
   
    private String nombre;
    private Double totalVentas;
    private Integer numeroVentas;

    public AsesorRanking() {}

    public AsesorRanking(String nombre, Double totalVentas, Integer numeroVentas) {
        this.nombre = nombre;
        this.totalVentas = totalVentas;
        this.numeroVentas = numeroVentas;
    }
}
