package upiicsa.dev.ServicioOptometria.administrador.application.port.out;

import upiicsa.dev.ServicioOptometria.administrador.domain.model.DashboardView;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface DashboardPort {
    String findBranchName(Integer branchId);

    BigDecimal salesTotal(LocalDateTime from, LocalDateTime to, Integer branchId);

    BigDecimal dailyGoal(Integer branchId);

    List<DashboardView.InventoryAlert> inventoryAlerts(Integer branchId);

    List<DashboardView.AdvisorRanking> advisorRanking(Integer branchId);
}
