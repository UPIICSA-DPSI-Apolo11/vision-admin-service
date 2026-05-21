package upiicsa.dev.ServicioOptometria.administrador.domain.policy;

import upiicsa.dev.ServicioOptometria.administrador.domain.exception.ForbiddenException;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.ActorContext;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.AdminRole;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.ManagedUser;

import java.util.Objects;

public class AdminAuthorizationPolicy {

    public void requireAdministrator(ActorContext actor) {
        if (actor == null || actor.role() == null || !actor.role().isAdministrator()) {
            throw new ForbiddenException("Se requiere rol administrador");
        }
    }

    public void requireA1(ActorContext actor) {
        requireAdministrator(actor);
        if (!actor.isA1()) {
            throw new ForbiddenException("Acceso exclusivo para Administrador A1");
        }
    }

    public void requireCanManageRole(ActorContext actor, AdminRole targetRole, Integer targetBranch) {
        requireAdministrator(actor);
        if (actor.isA1()) {
            return;
        }
        if (!targetRole.isOperational()) {
            throw new ForbiddenException("A2 no puede gestionar administradores");
        }
        if (actor.branchId() == null || !Objects.equals(actor.branchId(), targetBranch)) {
            throw new ForbiddenException("A2 solo puede gestionar personal operativo de su sucursal");
        }
    }

    public void requireCanReadUser(ActorContext actor, ManagedUser user) {
        requireCanManageRole(actor, user.role(), user.idSucursal());
    }

    public boolean canSeeSystemModules(ActorContext actor) {
        return actor != null && actor.isA1();
    }
}
