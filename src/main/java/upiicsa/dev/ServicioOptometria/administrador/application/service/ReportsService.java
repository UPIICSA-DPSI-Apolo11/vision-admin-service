package upiicsa.dev.ServicioOptometria.administrador.application.service;

import org.springframework.stereotype.Service;
import upiicsa.dev.ServicioOptometria.administrador.application.port.in.ReportsUseCase;
import upiicsa.dev.ServicioOptometria.administrador.application.port.out.AuditPort;
import upiicsa.dev.ServicioOptometria.administrador.application.port.out.BusinessChecksPort;
import upiicsa.dev.ServicioOptometria.administrador.application.port.out.InventoryPort;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.ActorContext;
import upiicsa.dev.ServicioOptometria.administrador.domain.policy.AdminAuthorizationPolicy;

import java.time.LocalDate;

@Service
public class ReportsService implements ReportsUseCase {
    private final BusinessChecksPort checksPort;
    private final InventoryPort inventoryPort;
    private final AuditPort auditPort;
    private final AdminAuthorizationPolicy policy = new AdminAuthorizationPolicy();

    public ReportsService(BusinessChecksPort checksPort, InventoryPort inventoryPort, AuditPort auditPort) {
        this.checksPort = checksPort;
        this.inventoryPort = inventoryPort;
        this.auditPort = auditPort;
    }

    @Override
    public OperationalReport exportOperationalReport(ActorContext actor, LocalDate from, LocalDate to) {
        policy.requireAdministrator(actor);
        OperationalReport report = new OperationalReport(from, to, checksPort.salesTotal(from, to), checksPort.countSales(from, to), inventoryPort.countMovements(from, to));
        auditPort.record(actor, "Reportes", null, "EXPORT", null, report.toString());
        return report;
    }
}
