package upiicsa.dev.ServicioOptometria.Domain.Models;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "ventas")
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idVenta;

    @Column(name = "id_usuario", nullable = false)
    private Integer idUsuario; // asesor

    @Column(nullable = false)
    private Double total;

    @Column(name = "numero_productos")
    private Integer numeroProductos;

    @Column(name = "fecha_venta")
    private LocalDateTime fechaVenta;

    public Venta() {}
}
