package upiicsa.dev.ServicioOptometria.administrador.application.port.in;

import upiicsa.dev.ServicioOptometria.administrador.domain.model.*;

import java.util.List;

public interface ManageUsersUseCase {
    ManagedUser create(ActorContext actor, CreateUserCommand command);

    ManagedUser update(ActorContext actor, Integer userId, UpdateUserCommand command);

    ManagedUser getById(ActorContext actor, Integer userId);

    List<ManagedUser> list(ActorContext actor, UserCategory category);

    ArchiveUserResult archive(ActorContext actor, Integer userId, boolean force);

    record ArchiveUserResult(boolean archived, boolean requiresConfirmation, String message) {
    }
}
