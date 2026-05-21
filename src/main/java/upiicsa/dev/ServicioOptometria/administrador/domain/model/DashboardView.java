package upiicsa.dev.ServicioOptometria.administrador.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record DashboardView(
        LocalDate fecha,
        Integer idSucursal,
        String sucursal,
        String rol,
        SalesMetrics ventas,
        List<InventoryAlert> inventario,
        List<AdvisorRanking> rankingAsesores,
        List<QuickAccess> accesosRapidos,
        LocalDateTime ultimaActualizacion
) {
    public record SalesMetrics(BigDecimal dia, BigDecimal semana, BigDecimal mes, BigDecimal metaDiaria, BigDecimal progresoMetaDiaria) {
    }

    public record InventoryAlert(Integer idProducto, String producto, Integer stockActual, Integer stockMinimo, String estado, boolean numeroRojo, String motivo) {
    }

    public record AdvisorRanking(Integer idAsesor, String nombre, BigDecimal totalVentas, Long numeroVentas) {
    }

    public record QuickAccess(String modulo, String path, boolean visible) {
    }
}
