package upiicsa.dev.ServicioOptometria.administrador.application.port.out;

import java.time.LocalDateTime;

public interface BusinessChecksPort {
    boolean hasRecentSales(Integer subjectId, LocalDateTime since);

    boolean hasPatientsWaiting(Integer optometristId);

    long countSales(java.time.LocalDate from, java.time.LocalDate to);

    java.math.BigDecimal salesTotal(java.time.LocalDate from, java.time.LocalDate to);
}
