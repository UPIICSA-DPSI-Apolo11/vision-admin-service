package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Cat_Sucursales")
public class SucursalEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Sucursal")
    public Integer id;

    @Column(name = "Nombre_Sucursal", nullable = false, length = 100)
    public String nombre;
}
