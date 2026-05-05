package upiicsa.dev.ServicioOptometria.Domain.Models;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "Inventario")
public class Inventario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Inventario")
    private Integer idInventario;

    @Column(name = "ID_Producto", nullable = false)
    private Integer idProducto;

    @Column(name = "Stock_Actual")
    private Integer stockActual;

    @Column(name = "Ubicacion")
    private String ubicacion;

    @Column(name = "ID_Estatus")
    private Integer estatus;

    @Column(name = "Creado_Por")
    private String creadoPor;

    @Column(name = "Fecha_Creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "Modificado_Por")
    private String modificadoPor;

    @Column(name = "Fecha_Modificacion")
    private LocalDateTime fechaModificacion;

    public Inventario() {}
}
