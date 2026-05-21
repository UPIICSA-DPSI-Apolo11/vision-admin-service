package upiicsa.dev.ServicioOptometria.administrador.application.port.in;

import upiicsa.dev.ServicioOptometria.administrador.domain.model.ActorContext;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface ReportsUseCase {
    OperationalReport exportOperationalReport(ActorContext actor, LocalDate from, LocalDate to);

    record OperationalReport(LocalDate from, LocalDate to, BigDecimal totalVentas, Long ventas, Long movimientosInventario) {
    }
}
