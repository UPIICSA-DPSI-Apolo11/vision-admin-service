package upiicsa.dev.ServicioOptometria.Domain.Models;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDateTime;

@Entity
@Table(name = "inventario")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Inventario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_inventario")
    private Integer idInventario;

    // 🔥 RELACIÓN CORRECTA (AQUÍ ESTABA TU ERROR ANTES)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_producto", nullable = false)
    private Producto producto;

    @Column(name = "stock_actual")
    private Integer stockActual;

    @Column(name = "ubicacion")
    private String ubicacion;

    @Column(name = "id_estatus")
    private Integer idEstatus; 
    // Disponible | Agotado | En_Transito

    @Column(name = "id_sujeto")
    private Integer idSujeto;

    @Column(name = "creado_por")
    private String creadoPor;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "modificado_por")
    private String modificadoPor;

    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;
}
