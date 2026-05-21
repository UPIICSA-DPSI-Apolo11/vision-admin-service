package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "Cat_Productos")
public class ProductoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Producto")
    public Integer id;

    @Column(name = "Codigo_Folio", nullable = false, length = 50, unique = true)
    public String codigoFolio;

    @Column(name = "Nombre_Modelo", nullable = false, length = 100)
    public String nombreModelo;

    @Column(name = "Marca", length = 50)
    public String marca;

    @Column(name = "Categoria", length = 50)
    public String categoria;

    @Column(name = "Precio_Venta")
    public BigDecimal precioVenta;

    @Column(name = "ID_Estatus")
    public Integer idEstatus;
}
