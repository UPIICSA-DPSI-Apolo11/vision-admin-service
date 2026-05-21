package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Inventario")
public class InventarioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Inventario")
    public Integer id;

    @Column(name = "ID_Producto", nullable = false)
    public Integer idProducto;

    @Column(name = "Stock_Actual")
    public Integer stockActual;

    @Column(name = "Stock_Minimo")
    public Integer stockMinimo;

    @Column(name = "Ubicacion", length = 100)
    public String ubicacion;

    @Column(name = "ID_Estatus")
    public Integer idEstatus;

    @Column(name = "Modificado_Por", length = 100)
    public String modificadoPor;

    @Column(name = "Fecha_Modificacion")
    public LocalDateTime fechaModificacion;
}
