package upiicsa.dev.ServicioOptometria.Domain.Services;

import org.springframework.stereotype.Service;
import upiicsa.dev.ServicioOptometria.Domain.Repositories.VentaRepository;
import upiicsa.dev.ServicioOptometria.Domain.Repositories.InventarioRepository;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class DashboardServiceImpl implements DashboardService {

    private final VentaRepository ventaRepository;
    private final InventarioRepository inventarioRepository;

    public DashboardServiceImpl(VentaRepository ventaRepository,
                                InventarioRepository inventarioRepository) {
        this.ventaRepository = ventaRepository;
        this.inventarioRepository = inventarioRepository;
    }

    @Override
    public Map<String, Object> obtenerDashboardA1() {

        Map<String, Object> response = new HashMap<>();

        try {
            response.put("fechaActual", LocalDateTime.now());
            response.put("sucursal", "Sucursal Principal");
            response.put("ultimaActualizacion", LocalDateTime.now());
            response.put("rol", "A1");

            response.put("metricasVentas", obtenerMetricasVentas("dia"));

            return response;
        } catch (Exception e) {
            System.err.println("Error en obtenerDashboardA1: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    @Override
    public Map<String, Object> obtenerDashboardA2() {

        Map<String, Object> response = new HashMap<>();

        response.put("fechaActual", LocalDateTime.now());
        response.put("sucursal", "Sucursal Principal");
        response.put("ultimaActualizacion", LocalDateTime.now());
        response.put("rol", "A2");

        response.put("inventario", inventarioRepository.findAll());

        response.put("topAsesores", obtenerTopAsesores());

        response.put("accesos", List.of(
                "Crear Usuario",
                "Modificar Usuario",
                "Deshabilitar Usuario",
                "Gestionar Inventario"
        ));

        return response;
    }

    @Override
    public Map<String, Object> obtenerMetricasVentas(String rango) {

        Map<String, Object> metricas = new HashMap<>();

        Double total = Optional.ofNullable(ventaRepository.getTotalVentas()).orElse(0.0);

        metricas.put("totalVentas", total);
        metricas.put("porcentajeCambio", 5.5); // mock
        metricas.put("metaCumplida", 80); // mock

        return metricas;
    }

    private List<Map<String, Object>> obtenerTopAsesores() {

        List<Object[]> resultados = ventaRepository.getTopAsesores();

        List<Map<String, Object>> lista = new ArrayList<>();

        for (Object[] row : resultados) {
            Map<String, Object> asesor = new HashMap<>();
            asesor.put("nombre", row[0]);
            asesor.put("totalVentas", row[1]);
            asesor.put("numeroVentas", row[2]);
            lista.add(asesor);
        }

        return lista;
    }
}