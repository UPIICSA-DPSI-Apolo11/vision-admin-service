package upiicsa.dev.ServicioOptometria.administrador.domain.policy;

import org.junit.jupiter.api.Test;
import upiicsa.dev.ServicioOptometria.administrador.domain.exception.ForbiddenException;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class AdminAuthorizationPolicyTest {
    private final AdminAuthorizationPolicy policy = new AdminAuthorizationPolicy();

    @Test
    void a2CannotManageAdministrators() {
        ActorContext a2 = new ActorContext(10, AdminRole.A2_ENCARGADO, 3, "a2", "127.0.0.1");
        assertThrows(ForbiddenException.class, () -> policy.requireCanManageRole(a2, AdminRole.A1_GERENTE, 3));
        assertThrows(ForbiddenException.class, () -> policy.requireCanManageRole(a2, AdminRole.A2_ENCARGADO, 3));
    }

    @Test
    void a2CanManageOperationalUsersInOwnBranch() {
        ActorContext a2 = new ActorContext(10, AdminRole.A2_ENCARGADO, 3, "a2", "127.0.0.1");
        assertDoesNotThrow(() -> policy.requireCanManageRole(a2, AdminRole.ASESOR_VENTAS, 3));
        assertThrows(ForbiddenException.class, () -> policy.requireCanManageRole(a2, AdminRole.ASESOR_VENTAS, 4));
    }

    @Test
    void a1CanManageAnyRole() {
        ActorContext a1 = new ActorContext(1, AdminRole.A1_GERENTE, null, "a1", "127.0.0.1");
        assertDoesNotThrow(() -> policy.requireCanManageRole(a1, AdminRole.A2_ENCARGADO, 9));
        assertDoesNotThrow(() -> policy.requireCanManageRole(a1, AdminRole.OPTOMETRISTA, 2));
    }

    @Test
    void a2CannotReadAdminUser() {
        ActorContext a2 = new ActorContext(10, AdminRole.A2_ENCARGADO, 3, "a2", "127.0.0.1");
        ManagedUser admin = new ManagedUser(1, "Ana", "Gerente", null, null, LocalDate.now(), "F", 1,
                "A1", AdminRole.A1_GERENTE, 3, LocalDate.now(), "ana", "ana@test.com", null, LocalDateTime.now(), null);
        assertThrows(ForbiddenException.class, () -> policy.requireCanReadUser(a2, admin));
    }
}
