package upiicsa.dev.ServicioOptometria.administrador.application.service;

import org.springframework.stereotype.Service;
import upiicsa.dev.ServicioOptometria.administrador.application.port.in.AdminDashboardUseCase;
import upiicsa.dev.ServicioOptometria.administrador.application.port.out.DashboardPort;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.ActorContext;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.DashboardView;
import upiicsa.dev.ServicioOptometria.administrador.domain.policy.AdminAuthorizationPolicy;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class AdminDashboardService implements AdminDashboardUseCase {
    private final DashboardPort dashboardPort;
    private final AdminAuthorizationPolicy policy = new AdminAuthorizationPolicy();

    public AdminDashboardService(DashboardPort dashboardPort) {
        this.dashboardPort = dashboardPort;
    }

    @Override
    public DashboardView getDashboard(ActorContext actor) {
        policy.requireAdministrator(actor);
        LocalDate today = LocalDate.now();
        Integer branchId = actor.branchId();
        LocalDateTime dayStart = today.atStartOfDay();
        LocalDateTime now = LocalDateTime.now();
        BigDecimal day = dashboardPort.salesTotal(dayStart, now, branchId);
        BigDecimal week = dashboardPort.salesTotal(today.minusDays(6).atStartOfDay(), now, branchId);
        BigDecimal month = dashboardPort.salesTotal(today.withDayOfMonth(1).atStartOfDay(), now, branchId);
        BigDecimal goal = dashboardPort.dailyGoal(branchId);
        BigDecimal progress = goal.signum() == 0 ? BigDecimal.ZERO : day.multiply(BigDecimal.valueOf(100)).divide(goal, 2, RoundingMode.HALF_UP);

        return new DashboardView(
                today,
                branchId,
                dashboardPort.findBranchName(branchId),
                actor.role().code(),
                new DashboardView.SalesMetrics(day, week, month, goal, progress),
                dashboardPort.inventoryAlerts(branchId),
                dashboardPort.advisorRanking(branchId),
                quickAccesses(actor),
                LocalDateTime.of(today, LocalTime.now())
        );
    }

    private List<DashboardView.QuickAccess> quickAccesses(ActorContext actor) {
        List<DashboardView.QuickAccess> accesses = new ArrayList<>();
        accesses.add(new DashboardView.QuickAccess("Usuarios", "/api/admin/usuarios", true));
        accesses.add(new DashboardView.QuickAccess("Inventario", "/api/admin/inventario", true));
        accesses.add(new DashboardView.QuickAccess("Reportes", "/api/admin/reportes/operativo", true));
        if (policy.canSeeSystemModules(actor)) {
            accesses.add(new DashboardView.QuickAccess("Configuracion del Sistema", "/api/admin/configuracion", true));
            accesses.add(new DashboardView.QuickAccess("Sucursales", "/api/admin/sucursales", true));
        }
        return accesses;
    }
}
