package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.adapter;

import org.springframework.stereotype.Component;
import upiicsa.dev.ServicioOptometria.administrador.application.port.out.DashboardPort;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.DashboardView;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity.InventarioEntity;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity.ProductoEntity;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.repository.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class DashboardPersistenceAdapter implements DashboardPort {
    private final SucursalJpaRepository sucursalRepository;
    private final VentaEncabezadoJpaRepository ventaRepository;
    private final InventarioJpaRepository inventarioRepository;
    private final ProductoJpaRepository productoRepository;

    public DashboardPersistenceAdapter(SucursalJpaRepository sucursalRepository, VentaEncabezadoJpaRepository ventaRepository,
                                       InventarioJpaRepository inventarioRepository, ProductoJpaRepository productoRepository) {
        this.sucursalRepository = sucursalRepository;
        this.ventaRepository = ventaRepository;
        this.inventarioRepository = inventarioRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    public String findBranchName(Integer branchId) {
        if (branchId == null) {
            return "Todas las sucursales";
        }
        try {
            return sucursalRepository.findById(branchId).map(sucursal -> sucursal.nombre).orElse("Sucursal " + branchId);
        } catch (RuntimeException ex) {
            return "Sucursal " + branchId;
        }
    }

    @Override
    public BigDecimal salesTotal(LocalDateTime from, LocalDateTime to, Integer branchId) {
        return ventaRepository.sumBetween(from, to);
    }

    @Override
    public BigDecimal dailyGoal(Integer branchId) {
        return BigDecimal.valueOf(10000);
    }

    @Override
    public List<DashboardView.InventoryAlert> inventoryAlerts(Integer branchId) {
        return inventarioRepository.findAll().stream().map(this::alert).toList();
    }

    @Override
    public List<DashboardView.AdvisorRanking> advisorRanking(Integer branchId) {
        return ventaRepository.rankingAsesores().stream().limit(10).map(row -> new DashboardView.AdvisorRanking(
                (Integer) row[0],
                ((String) row[1] + " " + (String) row[2]).trim(),
                (BigDecimal) row[3],
                (Long) row[4]
        )).toList();
    }

    private DashboardView.InventoryAlert alert(InventarioEntity inv) {
        ProductoEntity producto = productoRepository.findById(inv.idProducto).orElse(null);
        int stock = inv.stockActual == null ? 0 : inv.stockActual;
        int minimo = inv.stockMinimo == null ? 0 : inv.stockMinimo;
        String estado = stock <= 0 ? "CRITICO" : stock <= minimo ? "BAJO" : "NORMAL";
        boolean numeroRojo = "CRITICO".equals(estado);
        String motivo = numeroRojo ? "Stock critico o agotado" : null;
        return new DashboardView.InventoryAlert(inv.idProducto, producto == null ? "Producto " + inv.idProducto : producto.nombreModelo, stock, minimo, estado, numeroRojo, motivo);
    }
}
