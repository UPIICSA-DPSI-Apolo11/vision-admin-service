package upiicsa.dev.ServicioOptometria.Domain.Models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cat_productos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_producto")
    private Integer idProducto;

    @Column(name = "codigo_folio", unique = true, nullable = false, length = 50)
    private String codigoFolio;

    @Column(name = "nombre_modelo", nullable = false, length = 100)
    private String nombreModelo;

    @Column(name = "marca", length = 50)
    private String marca;

    @Column(name = "categoria", length = 50)
    private String categoria; 
    // Puedes usar tu clase CategoriaProducto

    @Column(name = "precio_costo")
    private Double precioCosto;

    @Column(name = "precio_venta", nullable = false)
    private Double precioVenta;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "id_estatus")
    private Integer idEstatus;

    @Column(name = "registro")
    private String registro;

}
