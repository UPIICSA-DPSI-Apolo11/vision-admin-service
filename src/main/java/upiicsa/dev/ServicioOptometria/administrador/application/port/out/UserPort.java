package upiicsa.dev.ServicioOptometria.administrador.application.port.out;

import upiicsa.dev.ServicioOptometria.administrador.domain.model.*;

import java.util.List;
import java.util.Optional;

public interface UserPort {
    ManagedUser save(CreateUserCommand command, String passwordHash, String createdBy);

    ManagedUser update(Integer userId, UpdateUserCommand command, String passwordHash, String modifiedBy);

    Optional<ManagedUser> findById(Integer userId);

    List<ManagedUser> findAll();

    List<ManagedUser> findByRolesAndBranch(List<AdminRole> roles, Integer branchId);

    boolean existsByCurp(String curp, Integer excludingUserId);

    boolean existsByUsername(String username, Integer excludingUserId);

    boolean existsByEmail(String email, Integer excludingUserId);

    boolean existsByMatricula(String matricula, Integer excludingUserId);

    long countActiveA1();

    void archive(Integer userId, String modifiedBy);
}
