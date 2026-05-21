package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Movimientos_Inventario")
public class MovimientoInventarioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Movimiento")
    public Integer id;

    @Column(name = "ID_Inventario", nullable = false)
    public Integer idInventario;

    @Column(name = "ID_Sujeto", nullable = false)
    public Integer idSujeto;

    @Column(name = "Tipo_Movimiento", nullable = false, length = 20)
    public String tipoMovimiento;

    @Column(name = "Cantidad", nullable = false)
    public Integer cantidad;

    @Column(name = "Motivo", columnDefinition = "TEXT")
    public String motivo;

    @Column(name = "Referencia_Externa", length = 50)
    public String referenciaExterna;

    @Column(name = "Fecha_Movimiento")
    public LocalDateTime fechaMovimiento;
}
