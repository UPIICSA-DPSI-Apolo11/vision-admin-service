package upiicsa.dev.ServicioOptometria.administrador.infrastructure.web;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import upiicsa.dev.ServicioOptometria.administrador.application.port.in.*;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.*;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.security.LimboActorResolver;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.web.dto.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final LimboActorResolver actorResolver;
    private final AdminDashboardUseCase dashboardUseCase;
    private final ManageUsersUseCase usersUseCase;
    private final ManageInventoryUseCase inventoryUseCase;
    private final ReportsUseCase reportsUseCase;
    private final SystemConfigurationUseCase configurationUseCase;
    private final AuditUseCase auditUseCase;

    public AdminController(LimboActorResolver actorResolver, AdminDashboardUseCase dashboardUseCase, ManageUsersUseCase usersUseCase,
                           ManageInventoryUseCase inventoryUseCase, ReportsUseCase reportsUseCase,
                           SystemConfigurationUseCase configurationUseCase, AuditUseCase auditUseCase) {
        this.actorResolver = actorResolver;
        this.dashboardUseCase = dashboardUseCase;
        this.usersUseCase = usersUseCase;
        this.inventoryUseCase = inventoryUseCase;
        this.reportsUseCase = reportsUseCase;
        this.configurationUseCase = configurationUseCase;
        this.auditUseCase = auditUseCase;
    }

    @GetMapping("/dashboard")
    public DashboardView dashboard(HttpServletRequest request) {
        return dashboardUseCase.getDashboard(actor(request));
    }

    @GetMapping("/usuarios")
    public List<UserResponse> listUsers(@RequestParam(required = false) UserCategory categoria, HttpServletRequest request) {
        return usersUseCase.list(actor(request), categoria).stream().map(UserResponse::from).toList();
    }

    @GetMapping("/usuarios/administradores")
    public List<UserResponse> listAdmins(HttpServletRequest request) {
        return usersUseCase.list(actor(request), UserCategory.ADMINISTRADOR).stream().map(UserResponse::from).toList();
    }

    @GetMapping("/usuarios/asesores")
    public List<UserResponse> listAdvisors(HttpServletRequest request) {
        return usersUseCase.list(actor(request), UserCategory.ASESOR).stream().map(UserResponse::from).toList();
    }

    @GetMapping("/usuarios/optometristas")
    public List<UserResponse> listOptometrists(HttpServletRequest request) {
        return usersUseCase.list(actor(request), UserCategory.OPTOMETRISTA).stream().map(UserResponse::from).toList();
    }

    @GetMapping("/usuarios/tecnicos")
    public List<UserResponse> listTechnicians(HttpServletRequest request) {
        return usersUseCase.list(actor(request), UserCategory.TECNICO).stream().map(UserResponse::from).toList();
    }

    @GetMapping("/usuarios/{id}")
    public UserResponse getUser(@PathVariable Integer id, HttpServletRequest request) {
        return UserResponse.from(usersUseCase.getById(actor(request), id));
    }

    @PostMapping("/usuarios")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createUser(@RequestBody UserRequest body, HttpServletRequest request) {
        return UserResponse.from(usersUseCase.create(actor(request), body.toCreateCommand()));
    }

    @PutMapping("/usuarios/{id}")
    public UserUpdateResponse updateUser(@PathVariable Integer id, @RequestBody UserRequest body, HttpServletRequest request) {
        UserResponse user = UserResponse.from(usersUseCase.update(actor(request), id, body.toUpdateCommand()));
        return UserUpdateResponse.success(user);
    }

    @PatchMapping("/usuarios/{id}/archivar")
    public ManageUsersUseCase.ArchiveUserResult archiveUser(@PathVariable Integer id, @RequestParam(defaultValue = "false") boolean force, HttpServletRequest request) {
        return usersUseCase.archive(actor(request), id, force);
    }

    @GetMapping("/inventario")
    public List<InventoryItem> inventory(HttpServletRequest request) {
        return inventoryUseCase.list(actor(request));
    }

    @PostMapping("/inventario/movimientos")
    public InventoryItem inventoryMovement(@RequestBody InventoryMovementRequest body, HttpServletRequest request) {
        return inventoryUseCase.registerMovement(actor(request), body.toCommand());
    }

    @GetMapping("/reportes/operativo")
    public ReportsUseCase.OperationalReport operationalReport(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
            HttpServletRequest request) {
        return reportsUseCase.exportOperationalReport(actor(request), from, to);
    }

    @GetMapping("/configuracion")
    public SystemConfiguration configuration(HttpServletRequest request) {
        return configurationUseCase.get(actor(request));
    }

    @PutMapping("/configuracion")
    public SystemConfiguration updateConfiguration(@RequestBody SystemConfiguration configuration, HttpServletRequest request) {
        return configurationUseCase.update(actor(request), configuration);
    }

    @GetMapping("/auditoria")
    public List<AuditUseCase.AuditEntry> audit(HttpServletRequest request) {
        return auditUseCase.list(actor(request));
    }

    private ActorContext actor(HttpServletRequest request) {
        return actorResolver.resolve(request);
    }
}
