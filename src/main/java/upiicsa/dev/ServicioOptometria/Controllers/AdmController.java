package upiicsa.dev.ServicioOptometria.Controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import upiicsa.dev.ServicioOptometria.Domain.DTOs.UsuarioRequest;
import upiicsa.dev.ServicioOptometria.Domain.DTOs.UsuarioResponse;
import upiicsa.dev.ServicioOptometria.Domain.Services.UsuarioService;
import upiicsa.dev.ServicioOptometria.Domain.Services.DashboardService;
import upiicsa.dev.ServicioOptometria.Domain.Constants.Roles;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api")
public class AdmController {

    private final UsuarioService usuarioService;
    private final DashboardService dashboardService;

    public AdmController(UsuarioService usuarioService,
                         DashboardService dashboardService) {
        this.usuarioService = usuarioService;
        this.dashboardService = dashboardService;
    }

    // =====================================================
    // VALIDACIÓN DE ROLES
    // =====================================================
    private void validarRol(Integer rolActual, Integer... permitidos) {
        for (Integer rol : permitidos) {
            if (rol.equals(rolActual)) return;
        }
        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Acceso denegado");
    }

    // =====================================================
    // DASHBOARD A1
    // =====================================================
    @GetMapping("/dashboard/a1")
    public ResponseEntity<?> dashboardA1(
            @RequestHeader("X-ROL") Integer rolActual) {

        validarRol(rolActual, Roles.A1_GERENTE);

        return ResponseEntity.ok(dashboardService.obtenerDashboardA1());
    }

    // =====================================================
    // DASHBOARD A2
    // =====================================================
    @GetMapping("/dashboard/a2")
    public ResponseEntity<?> dashboardA2(
            @RequestHeader("X-ROL") Integer rolActual) {

        validarRol(rolActual, Roles.A2_EJECUTIVO);

        return ResponseEntity.ok(dashboardService.obtenerDashboardA2());
    }

    // =====================================================
    // CREAR USUARIO (AHORA CON DTO)
    // =====================================================
    @PostMapping("/usuarios")
    public ResponseEntity<UsuarioResponse> crearUsuario(
            @RequestHeader("X-ROL") Integer rolActual,
            @RequestHeader(value = "X-SUCURSAL", required = false) Integer sucursalActual,
            @RequestBody UsuarioRequest request) {

        validarRol(rolActual, Roles.A1_GERENTE, Roles.A2_EJECUTIVO);

        if (rolActual.equals(Roles.A2_EJECUTIVO) &&
                !Roles.puedeCrearRol(rolActual, request.getIdRol())) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "A2 solo puede crear usuarios operativos"
            );
        }

        UsuarioResponse response = usuarioService.crearUsuario(rolActual, sucursalActual, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // =====================================================
    // OBTENER USUARIOS
    // =====================================================
    @GetMapping("/usuarios")
    public ResponseEntity<List<UsuarioResponse>> obtenerUsuarios(
            @RequestHeader("X-ROL") Integer rolActual,
            @RequestHeader(value = "X-SUCURSAL", required = false) Integer sucursalActual) {

        validarRol(rolActual, Roles.A1_GERENTE, Roles.A2_EJECUTIVO);

        return ResponseEntity.ok(usuarioService.obtenerUsuarios(rolActual, sucursalActual));
    }

    // =====================================================
    // OBTENER USUARIO POR ID
    // =====================================================
    @GetMapping("/usuarios/{id}")
    public ResponseEntity<UsuarioResponse> obtenerUsuario(
            @RequestHeader("X-ROL") Integer rolActual,
            @RequestHeader(value = "X-SUCURSAL", required = false) Integer sucursalActual,
            @PathVariable Integer id) {

        validarRol(rolActual, Roles.A1_GERENTE, Roles.A2_EJECUTIVO);

        return ResponseEntity.ok(usuarioService.obtenerPorId(rolActual, sucursalActual, id));
    }

    // =====================================================
    // MODIFICAR USUARIO
    // =====================================================
    @PutMapping("/usuarios/{id}")
    public ResponseEntity<UsuarioResponse> modificarUsuario(
            @RequestHeader("X-ROL") Integer rolActual,
            @RequestHeader(value = "X-SUCURSAL", required = false) Integer sucursalActual,
            @PathVariable Integer id,
            @RequestBody UsuarioRequest request) {

        if (rolActual.equals(Roles.A2_EJECUTIVO) && request.getIdRol() != null &&
                !Roles.puedeCrearRol(rolActual, request.getIdRol())) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "A2 no puede asignar roles administrativos"
            );
        }

        return ResponseEntity.ok(
                usuarioService.modificarUsuario(rolActual, sucursalActual, id, request)
        );
    }

    // =====================================================
    // DESHABILITAR USUARIO
    // =====================================================
    @PatchMapping("/usuarios/{id}/deshabilitar")
    public ResponseEntity<String> deshabilitarUsuario(
            @RequestHeader("X-ROL") Integer rolActual,
            @RequestHeader(value = "X-SUCURSAL", required = false) Integer sucursalActual,
            @PathVariable Integer id) {

        usuarioService.deshabilitarUsuario(rolActual, sucursalActual, id);

        return ResponseEntity.ok("Usuario deshabilitado");
    }
}