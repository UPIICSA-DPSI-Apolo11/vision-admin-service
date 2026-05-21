package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.adapter;

import org.springframework.stereotype.Component;
import upiicsa.dev.ServicioOptometria.administrador.application.port.out.BusinessChecksPort;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.repository.AsignacionPacienteJpaRepository;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.repository.VentaEncabezadoJpaRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Component
public class BusinessChecksPersistenceAdapter implements BusinessChecksPort {
    private final VentaEncabezadoJpaRepository ventaRepository;
    private final AsignacionPacienteJpaRepository asignacionRepository;

    public BusinessChecksPersistenceAdapter(VentaEncabezadoJpaRepository ventaRepository, AsignacionPacienteJpaRepository asignacionRepository) {
        this.ventaRepository = ventaRepository;
        this.asignacionRepository = asignacionRepository;
    }

    @Override
    public boolean hasRecentSales(Integer subjectId, LocalDateTime since) {
        return ventaRepository.existsByIdAsesorAndFechaCreacionAfter(subjectId, since);
    }

    @Override
    public boolean hasPatientsWaiting(Integer optometristId) {
        return asignacionRepository.existsByIdOptometristaAndEstadoAsignacionIgnoreCase(optometristId, "ESPERA")
                || asignacionRepository.existsByIdOptometristaAndEstadoAsignacionIgnoreCase(optometristId, "LISTA_ESPERA");
    }

    @Override
    public long countSales(LocalDate from, LocalDate to) {
        return ventaRepository.countBetween(from.atStartOfDay(), LocalDateTime.of(to, LocalTime.MAX));
    }

    @Override
    public BigDecimal salesTotal(LocalDate from, LocalDate to) {
        return ventaRepository.sumBetween(from.atStartOfDay(), LocalDateTime.of(to, LocalTime.MAX));
    }
}
