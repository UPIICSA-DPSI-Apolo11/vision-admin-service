package upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.adapter;

import org.springframework.stereotype.Component;
import upiicsa.dev.ServicioOptometria.administrador.application.port.out.UserPort;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.*;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.entity.*;
import upiicsa.dev.ServicioOptometria.administrador.infrastructure.persistence.repository.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class UserPersistenceAdapter implements UserPort {
    private static final int ACTIVE = 1;
    private static final int ARCHIVED = 0;

    private final SujetoJpaRepository sujetoRepository;
    private final PerfilLaboralJpaRepository perfilRepository;
    private final CredencialesJpaRepository credencialesRepository;
    private final ContactoJpaRepository contactoRepository;

    public UserPersistenceAdapter(SujetoJpaRepository sujetoRepository, PerfilLaboralJpaRepository perfilRepository,
                                  CredencialesJpaRepository credencialesRepository, ContactoJpaRepository contactoRepository) {
        this.sujetoRepository = sujetoRepository;
        this.perfilRepository = perfilRepository;
        this.credencialesRepository = credencialesRepository;
        this.contactoRepository = contactoRepository;
    }

    @Override
    public ManagedUser save(CreateUserCommand command, String passwordHash, String createdBy) {
        LocalDateTime now = LocalDateTime.now();
        SujetoEntity sujeto = new SujetoEntity();
        sujeto.nombre = command.nombre();
        sujeto.apellidoPaterno = command.apellidoPaterno();
        sujeto.apellidoMaterno = command.apellidoMaterno();
        sujeto.curp = command.curp();
        sujeto.fechaNacimiento = command.fechaNacimiento();
        sujeto.genero = command.genero();
        sujeto.idEstatus = ACTIVE;
        sujeto.creadoPor = createdBy;
        sujeto.fechaCreacion = now;
        sujeto = sujetoRepository.save(sujeto);

        PerfilLaboralEntity perfil = new PerfilLaboralEntity();
        perfil.idSujeto = sujeto.id;
        perfil.matricula = command.effectiveMatricula();
        perfil.idRol = command.role().id();
        perfil.idSucursal = command.idSucursal();
        perfil.fechaIngreso = command.fechaIngreso();
        perfil.creadoPor = createdBy;
        perfil.fechaCreacion = now;
        perfilRepository.save(perfil);

        CredencialesEntity credenciales = new CredencialesEntity();
        credenciales.idSujeto = sujeto.id;
        credenciales.username = command.username();
        credenciales.passwordHash = passwordHash;
        credenciales.salt = UUID.randomUUID().toString();
        credenciales.creadoPor = createdBy;
        credenciales.fechaCreacion = now;
        credencialesRepository.save(credenciales);

        ContactoEntity contacto = new ContactoEntity();
        contacto.idSujeto = sujeto.id;
        contacto.correo = command.correo();
        contacto.telefonoCelular = command.telefono();
        contacto.creadoPor = createdBy;
        contacto.fechaCreacion = now;
        contactoRepository.save(contacto);

        return map(sujeto, perfil, credenciales, contacto);
    }

    @Override
    public ManagedUser update(Integer userId, UpdateUserCommand command, String passwordHash, String modifiedBy) {
        LocalDateTime now = LocalDateTime.now();
        SujetoEntity sujeto = sujetoRepository.findById(userId).orElseThrow();
        PerfilLaboralEntity perfil = perfilRepository.findByIdSujeto(userId).orElseThrow();
        CredencialesEntity credenciales = credencialesRepository.findByIdSujeto(userId).orElseThrow();
        ContactoEntity contacto = contactoRepository.findFirstByIdSujeto(userId).orElseGet(() -> {
            ContactoEntity nuevo = new ContactoEntity();
            nuevo.idSujeto = userId;
            nuevo.creadoPor = modifiedBy;
            nuevo.fechaCreacion = now;
            return nuevo;
        });

        if (command.nombre() != null) sujeto.nombre = command.nombre();
        if (command.apellidoPaterno() != null) sujeto.apellidoPaterno = command.apellidoPaterno();
        if (command.apellidoMaterno() != null) sujeto.apellidoMaterno = command.apellidoMaterno();
        if (command.curp() != null) sujeto.curp = command.curp();
        if (command.fechaNacimiento() != null) sujeto.fechaNacimiento = command.fechaNacimiento();
        if (command.genero() != null) sujeto.genero = command.genero();
        sujeto.modificadoPor = modifiedBy;
        sujeto.fechaModificacion = now;

        if (command.effectiveMatricula() != null) perfil.matricula = command.effectiveMatricula();
        if (command.role() != null) perfil.idRol = command.role().id();
        if (command.idSucursal() != null) perfil.idSucursal = command.idSucursal();
        if (command.fechaIngreso() != null) perfil.fechaIngreso = command.fechaIngreso();
        perfil.modificadoPor = modifiedBy;
        perfil.fechaModificacion = now;

        if (command.username() != null) credenciales.username = command.username();
        if (passwordHash != null) {
            credenciales.passwordHash = passwordHash;
            credenciales.salt = UUID.randomUUID().toString();
        }
        credenciales.modificadoPor = modifiedBy;
        credenciales.fechaModificacion = now;

        if (command.correo() != null) contacto.correo = command.correo();
        if (command.telefono() != null) contacto.telefonoCelular = command.telefono();
        contacto.modificadoPor = modifiedBy;
        contacto.fechaModificacion = now;

        sujetoRepository.save(sujeto);
        perfilRepository.save(perfil);
        credencialesRepository.save(credenciales);
        contactoRepository.save(contacto);
        return map(sujeto, perfil, credenciales, contacto);
    }

    @Override
    public Optional<ManagedUser> findById(Integer userId) {
        return sujetoRepository.findById(userId).map(this::mapWithRelations);
    }

    @Override
    public List<ManagedUser> findAll() {
        return sujetoRepository.findAll().stream().map(this::mapWithRelations).toList();
    }

    @Override
    public List<ManagedUser> findByRolesAndBranch(List<AdminRole> roles, Integer branchId) {
        List<Integer> roleIds = roles.stream().map(AdminRole::id).toList();
        return perfilRepository.findByIdRolInAndIdSucursal(roleIds, branchId).stream()
                .map(perfil -> sujetoRepository.findById(perfil.idSujeto).map(this::mapWithRelations).orElse(null))
                .filter(java.util.Objects::nonNull)
                .toList();
    }

    @Override
    public boolean existsByCurp(String curp, Integer excludingUserId) {
        return excludingUserId == null ? sujetoRepository.existsByCurp(curp) : sujetoRepository.existsByCurpAndIdNot(curp, excludingUserId);
    }

    @Override
    public boolean existsByUsername(String username, Integer excludingUserId) {
        return excludingUserId == null ? credencialesRepository.existsByUsername(username) : credencialesRepository.existsByUsernameAndIdSujetoNot(username, excludingUserId);
    }

    @Override
    public boolean existsByEmail(String email, Integer excludingUserId) {
        return excludingUserId == null ? contactoRepository.existsByCorreoIgnoreCase(email) : contactoRepository.existsByCorreoIgnoreCaseAndIdSujetoNot(email, excludingUserId);
    }

    @Override
    public boolean existsByMatricula(String matricula, Integer excludingUserId) {
        return excludingUserId == null ? perfilRepository.existsByMatricula(matricula) : perfilRepository.existsByMatriculaAndIdSujetoNot(matricula, excludingUserId);
    }

    @Override
    public long countActiveA1() {
        return perfilRepository.countActiveA1();
    }

    @Override
    public void archive(Integer userId, String modifiedBy) {
        SujetoEntity sujeto = sujetoRepository.findById(userId).orElseThrow();
        sujeto.idEstatus = ARCHIVED;
        sujeto.modificadoPor = modifiedBy;
        sujeto.fechaModificacion = LocalDateTime.now();
        sujetoRepository.save(sujeto);
    }

    private ManagedUser mapWithRelations(SujetoEntity sujeto) {
        PerfilLaboralEntity perfil = perfilRepository.findByIdSujeto(sujeto.id).orElse(null);
        CredencialesEntity credenciales = credencialesRepository.findByIdSujeto(sujeto.id).orElse(null);
        ContactoEntity contacto = contactoRepository.findFirstByIdSujeto(sujeto.id).orElse(null);
        return map(sujeto, perfil, credenciales, contacto);
    }

    private ManagedUser map(SujetoEntity s, PerfilLaboralEntity p, CredencialesEntity c, ContactoEntity con) {
        AdminRole role = p == null ? AdminRole.ASESOR_VENTAS : AdminRole.fromId(p.idRol);
        return new ManagedUser(
                s.id, s.nombre, s.apellidoPaterno, s.apellidoMaterno, s.curp, s.fechaNacimiento, s.genero, s.idEstatus,
                p == null ? null : p.matricula,
                role,
                p == null ? null : p.idSucursal,
                p == null ? null : p.fechaIngreso,
                c == null ? null : c.username,
                con == null ? null : con.correo,
                con == null ? null : con.telefonoCelular,
                s.fechaCreacion, s.fechaModificacion
        );
    }
}
