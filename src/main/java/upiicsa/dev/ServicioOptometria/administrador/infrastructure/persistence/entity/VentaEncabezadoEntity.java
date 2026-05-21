package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "Venta_Encabezado")
public class VentaEncabezadoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Venta")
    public Integer id;

    @Column(name = "ID_Sujeto_Asesor")
    public Integer idAsesor;

    @Column(name = "ID_Sujeto_Paciente")
    public Integer idPaciente;

    @Column(name = "Total_Venta")
    public BigDecimal totalVenta;

    @Column(name = "Fecha_Creacion")
    public LocalDateTime fechaCreacion;
}
