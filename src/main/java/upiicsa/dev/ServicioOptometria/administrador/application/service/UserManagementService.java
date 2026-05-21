package upiicsa.dev.ServicioOptometria.administrador.application.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import upiicsa.dev.ServicioOptometria.administrador.application.port.in.ManageUsersUseCase;
import upiicsa.dev.ServicioOptometria.administrador.application.port.out.*;
import upiicsa.dev.ServicioOptometria.administrador.domain.exception.BusinessRuleException;
import upiicsa.dev.ServicioOptometria.administrador.domain.exception.NotFoundException;
import upiicsa.dev.ServicioOptometria.administrador.domain.exception.ValidationException;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.*;
import upiicsa.dev.ServicioOptometria.administrador.domain.policy.AdminAuthorizationPolicy;

import java.time.LocalDateTime;
import java.util.List;
import java.util.regex.Pattern;

@Service
public class UserManagementService implements ManageUsersUseCase {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\d{10}$");
    private static final Pattern USERNAME_PATTERN = Pattern.compile("^[A-Za-z0-9._]+$");
    private static final Pattern PASSWORD_UPPERCASE_PATTERN = Pattern.compile("[A-Z]");
    private static final Pattern PASSWORD_LOWERCASE_PATTERN = Pattern.compile("[a-z]");
    private static final Pattern PASSWORD_DIGIT_PATTERN = Pattern.compile("\\d");
    private static final Pattern PASSWORD_SPECIAL_PATTERN = Pattern.compile("[^A-Za-z0-9]");

    private final UserPort userPort;
    private final BusinessChecksPort checksPort;
    private final AuditPort auditPort;
    private final PasswordHasher passwordHasher;
    private final AdminAuthorizationPolicy policy = new AdminAuthorizationPolicy();

    public UserManagementService(UserPort userPort, BusinessChecksPort checksPort, AuditPort auditPort, PasswordHasher passwordHasher) {
        this.userPort = userPort;
        this.checksPort = checksPort;
        this.auditPort = auditPort;
        this.passwordHasher = passwordHasher;
    }

    @Override
    @Transactional
    public ManagedUser create(ActorContext actor, CreateUserCommand command) {
        validateCreate(command);
        policy.requireCanManageRole(actor, command.role(), command.idSucursal());
        validateUniqueness(command.curp(), command.username(), command.correo(), command.effectiveMatricula(), command.role(), null);
        ManagedUser saved = userPort.save(command, passwordHasher.hash(command.password()), actor.username());
        auditPort.record(actor, "Sujeto", saved.id(), "CREATE", null, saved.toString());
        return saved;
    }

    @Override
    @Transactional
    public ManagedUser update(ActorContext actor, Integer userId, UpdateUserCommand command) {
        ManagedUser current = getExisting(userId);
        policy.requireCanReadUser(actor, current);
        validateUpdate(command);
        AdminRole targetRole = command.role() != null ? command.role() : current.role();
        Integer targetBranch = command.idSucursal() != null ? command.idSucursal() : current.idSucursal();
        policy.requireCanManageRole(actor, targetRole, targetBranch);
        validateUniqueness(command.curp(), command.username(), command.correo(), command.effectiveMatricula(), targetRole, userId);
        String passwordHash = command.password() == null || command.password().isBlank() ? null : passwordHasher.hash(command.password());
        ManagedUser updated = userPort.update(userId, command, passwordHash, actor.username());
        auditPort.record(actor, "Sujeto", userId, "UPDATE", current.toString(), updated.toString());
        return updated;
    }

    @Override
    public ManagedUser getById(ActorContext actor, Integer userId) {
        ManagedUser user = getExisting(userId);
        policy.requireCanReadUser(actor, user);
        return user;
    }

    @Override
    public List<ManagedUser> list(ActorContext actor, UserCategory category) {
        policy.requireAdministrator(actor);
        if (actor.isA1()) {
            List<ManagedUser> users = userPort.findAll();
            return category == null ? users : users.stream().filter(user -> user.category() == category).toList();
        }
        List<AdminRole> operational = List.of(AdminRole.ASESOR_VENTAS, AdminRole.OPTOMETRISTA, AdminRole.TECNICO_TALLER);
        List<ManagedUser> users = userPort.findByRolesAndBranch(operational, actor.branchId());
        return category == null ? users : users.stream().filter(user -> user.category() == category).toList();
    }

    @Override
    @Transactional
    public ArchiveUserResult archive(ActorContext actor, Integer userId, boolean force) {
        ManagedUser user = getExisting(userId);
        policy.requireCanReadUser(actor, user);
        if (user.role() == AdminRole.A1_GERENTE && userPort.countActiveA1() <= 1) {
            throw new BusinessRuleException("No se puede archivar al ultimo administrador A1 activo");
        }
        if (user.role() == AdminRole.OPTOMETRISTA && checksPort.hasPatientsWaiting(user.id())) {
            throw new BusinessRuleException("No se puede archivar al optometrista: tiene pacientes en lista de espera. Reasigne primero");
        }
        if ((user.role() == AdminRole.ASESOR_VENTAS || user.role() == AdminRole.TECNICO_TALLER)
                && checksPort.hasRecentSales(user.id(), LocalDateTime.now().minusDays(90)) && !force) {
            return new ArchiveUserResult(false, true, "El usuario tiene actividad reciente. Envie force=true para archivar conservando historial");
        }
        userPort.archive(userId, actor.username());
        auditPort.record(actor, "Sujeto", userId, "ARCHIVE", user.toString(), "{\"idEstatus\":0}");
        return new ArchiveUserResult(true, false, "Usuario archivado");
    }

    private ManagedUser getExisting(Integer userId) {
        return userPort.findById(userId).orElseThrow(() -> new NotFoundException("Usuario no encontrado"));
    }

    private void validateCreate(CreateUserCommand command) {
        if (isBlank(command.nombre()) || isBlank(command.apellidoPaterno()) || command.role() == null || command.idSucursal() == null) {
            throw new ValidationException("Nombre, apellido paterno, rol y sucursal son obligatorios");
        }
        if (isBlank(command.username()) || isBlank(command.password())) {
            throw new ValidationException("Username y password son obligatorios");
        }
        if ((command.role() == AdminRole.ASESOR_VENTAS || command.role() == AdminRole.TECNICO_TALLER) && isBlank(command.correo())) {
            throw new ValidationException("El correo es obligatorio para asesores y tecnicos");
        }
        if (command.role() == AdminRole.OPTOMETRISTA && isBlank(command.effectiveMatricula())) {
            throw new ValidationException("La cedula profesional es obligatoria para optometristas");
        }
        validateName(command.nombre(), "Nombre");
        validateName(command.apellidoPaterno(), "Apellido paterno");
        validateName(command.apellidoMaterno(), "Apellido materno");
        validateCurp(command.curp());
        validateEmail(command.correo());
        validatePhone(command.telefono());
        validateUsername(command.username());
        validatePassword(command.password());
    }

    private void validateUpdate(UpdateUserCommand command) {
        validateName(command.nombre(), "Nombre");
        validateName(command.apellidoPaterno(), "Apellido paterno");
        validateName(command.apellidoMaterno(), "Apellido materno");
        validateCurp(command.curp());
        validateEmail(command.correo());
        validatePhone(command.telefono());
        validateUsername(command.username());
        if (!isBlank(command.password())) {
            validatePassword(command.password());
        }
    }

    private void validateName(String value, String fieldName) {
        if (!isBlank(value) && value.chars().anyMatch(Character::isDigit)) {
            throw new ValidationException(fieldName + " no puede contener numeros");
        }
    }

    private void validateCurp(String curp) {
        if (!isBlank(curp) && curp.length() != 18) {
            throw new ValidationException("CURP debe tener 18 caracteres");
        }
    }

    private void validateEmail(String email) {
        if (!isBlank(email) && !EMAIL_PATTERN.matcher(email).matches()) {
            throw new ValidationException("Correo debe tener un formato valido");
        }
    }

    private void validatePhone(String phone) {
        if (!isBlank(phone) && !PHONE_PATTERN.matcher(phone).matches()) {
            throw new ValidationException("Telefono debe tener 10 digitos");
        }
    }

    private void validateUsername(String username) {
        if (!isBlank(username) && !USERNAME_PATTERN.matcher(username).matches()) {
            throw new ValidationException("Username solo puede contener letras, numeros, puntos y guiones bajos");
        }
    }

    private void validatePassword(String password) {
        if (password.length() < 8
                || !PASSWORD_UPPERCASE_PATTERN.matcher(password).find()
                || !PASSWORD_LOWERCASE_PATTERN.matcher(password).find()
                || !PASSWORD_DIGIT_PATTERN.matcher(password).find()
                || !PASSWORD_SPECIAL_PATTERN.matcher(password).find()) {
            throw new ValidationException("Password debe tener minimo 8 caracteres, una mayuscula, una minuscula, un numero y un caracter especial");
        }
    }

    private void validateUniqueness(String curp, String username, String email, String matricula, AdminRole role, Integer excludingUserId) {
        if (!isBlank(curp) && userPort.existsByCurp(curp, excludingUserId)) {
            throw new BusinessRuleException("CURP ya registrado");
        }
        if (!isBlank(username) && userPort.existsByUsername(username, excludingUserId)) {
            throw new BusinessRuleException("Username ya registrado");
        }
        if (!isBlank(email) && userPort.existsByEmail(email, excludingUserId)) {
            throw new BusinessRuleException("Correo ya registrado");
        }
        if (role == AdminRole.OPTOMETRISTA && !isBlank(matricula) && userPort.existsByMatricula(matricula, excludingUserId)) {
            throw new BusinessRuleException("Cedula profesional ya registrada");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
