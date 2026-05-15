package upiicsa.dev.ServicioOptometria.Domain.Services;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import upiicsa.dev.ServicioOptometria.Domain.Constants.Roles;
import upiicsa.dev.ServicioOptometria.Domain.DTOs.UsuarioRequest;
import upiicsa.dev.ServicioOptometria.Domain.DTOs.UsuarioResponse;
import upiicsa.dev.ServicioOptometria.Domain.Exceptions.BadRequestException;
import upiicsa.dev.ServicioOptometria.Domain.Exceptions.BusinessException;
import upiicsa.dev.ServicioOptometria.Domain.Exceptions.NotFoundException;
import upiicsa.dev.ServicioOptometria.Domain.Exceptions.UnauthorizedException;
import upiicsa.dev.ServicioOptometria.Domain.Models.*;
import upiicsa.dev.ServicioOptometria.Domain.Repositories.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final SujetoRepository sujetoRepo;
    private final PerfilLaboralRepository perfilRepo;
    private final CredencialesRepository credRepo;
    private final ContactoRepository contactoRepo;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UsuarioServiceImpl(SujetoRepository sujetoRepo,
                              PerfilLaboralRepository perfilRepo,
                              CredencialesRepository credRepo,
                              ContactoRepository contactoRepo) {
        this.sujetoRepo = sujetoRepo;
        this.perfilRepo = perfilRepo;
        this.credRepo = credRepo;
        this.contactoRepo = contactoRepo;
    }

    // =====================================================
    // CREAR USUARIO
    // =====================================================
    @Override
    @Transactional
    public UsuarioResponse crearUsuario(Integer rolActual, Integer sucursalActual, UsuarioRequest req) {

        validarSolicitudCreacion(rolActual, sucursalActual, req);

        if (sujetoRepo.existsByCurp(req.getCurp())) {
            throw new BusinessException("CURP ya registrado");
        }

        if (credRepo.existsByUsername(req.getUsername())) {
            throw new BusinessException("Nombre de usuario ya existe");
        }

        if (perfilRepo.existsByMatricula(req.getMatricula())) {
            throw new BusinessException("Matrícula ya registrada");
        }

        Sujeto sujeto = new Sujeto();
        sujeto.setNombre(req.getNombre());
        sujeto.setApellidoPaterno(req.getApellidoPaterno());
        sujeto.setApellidoMaterno(req.getApellidoMaterno());
        sujeto.setCurp(req.getCurp());
        sujeto.setFechaNacimiento(req.getFechaNacimiento());
        sujeto.setGenero(req.getGenero());
        sujeto.setIdEstatus(1);
        sujeto.setFechaCreacion(LocalDateTime.now());

        sujeto = sujetoRepo.save(sujeto);

        PerfilLaboral perfil = new PerfilLaboral();
        perfil.setSujeto(sujeto);
        perfil.setMatricula(req.getMatricula());
        perfil.setIdRol(req.getIdRol());
        perfil.setIdSucursal(req.getIdSucursal());
        perfil.setFechaIngreso(req.getFechaIngreso());
        perfil.setFechaCreacion(LocalDateTime.now());

        perfilRepo.save(perfil);

        Credenciales cred = new Credenciales();
        cred.setSujeto(sujeto);
        cred.setUsername(req.getUsername());
        cred.setPasswordHash(passwordEncoder.encode(req.getPassword()));
        cred.setSalt(UUID.randomUUID().toString());

        credRepo.save(cred);

        Contacto contacto = new Contacto();
        contacto.setSujeto(sujeto);
        contacto.setCorreo(req.getCorreo());
        contacto.setTelefonoCelular(req.getTelefono());

        contactoRepo.save(contacto);

        return mapToResponse(sujeto, perfil, cred, contacto);
    }

    // =====================================================
    // OBTENER TODOS
    // =====================================================
    @Override
    public List<UsuarioResponse> obtenerUsuarios(Integer rolActual, Integer sucursalActual) {
        if (rolActual == null) {
            throw new UnauthorizedException("Rol no proporcionado");
        }

        if (Objects.equals(rolActual, Roles.A1_GERENTE)) {
            return sujetoRepo.findAll().stream()
                    .map(this::mapCompleto)
                    .collect(Collectors.toList());
        }

        if (Objects.equals(rolActual, Roles.A2_EJECUTIVO)) {
            validarSucursalA2(sucursalActual);
            return perfilRepo.findByIdSucursalAndIdRolIn(sucursalActual, List.of(
                            Roles.ASESOR_VENTAS,
                            Roles.OPTOMETRISTA,
                            Roles.TECNICO_BISELADO))
                    .stream()
                    .map(PerfilLaboral::getSujeto)
                    .map(this::mapCompleto)
                    .collect(Collectors.toList());
        }

        throw new UnauthorizedException("No tiene permiso para listar usuarios");
    }

    // =====================================================
    // OBTENER POR ID
    // =====================================================
    @Override
    public UsuarioResponse obtenerPorId(Integer rolActual, Integer sucursalActual, Integer id) {
        Sujeto sujeto = sujetoRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado"));

        PerfilLaboral perfil = perfilRepo.findBySujeto(sujeto)
                .orElseThrow(() -> new BusinessException("Perfil laboral no encontrado"));

        validarAccesoUsuario(rolActual, sucursalActual, perfil);

        return mapCompleto(sujeto);
    }

    // =====================================================
    // MODIFICAR
    // =====================================================
    @Override
    @Transactional
    public UsuarioResponse modificarUsuario(Integer rolActual, Integer sucursalActual, Integer id, UsuarioRequest req) {

        Sujeto sujeto = sujetoRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado"));

        PerfilLaboral perfil = perfilRepo.findBySujeto(sujeto)
                .orElseThrow(() -> new BusinessException("Perfil laboral no encontrado"));

        validarAccesoUsuario(rolActual, sucursalActual, perfil);

        if (Objects.equals(rolActual, Roles.A2_EJECUTIVO) && req.getIdRol() != null &&
                !Roles.puedeCrearRol(rolActual, req.getIdRol())) {
            throw new UnauthorizedException("A2 no puede asignar roles administrativos");
        }

        if (Objects.equals(rolActual, Roles.A2_EJECUTIVO)) {
            validarSucursalA2(sucursalActual);
            if (req.getIdSucursal() != null && !Objects.equals(req.getIdSucursal(), sucursalActual)) {
                throw new UnauthorizedException("A2 solo puede modificar usuarios dentro de su sucursal");
            }
        }

        sujeto.setNombre(req.getNombre() != null ? req.getNombre() : sujeto.getNombre());
        sujeto.setApellidoPaterno(req.getApellidoPaterno() != null ? req.getApellidoPaterno() : sujeto.getApellidoPaterno());
        sujeto.setApellidoMaterno(req.getApellidoMaterno() != null ? req.getApellidoMaterno() : sujeto.getApellidoMaterno());
        sujeto.setCurp(req.getCurp() != null ? req.getCurp() : sujeto.getCurp());
        sujeto.setFechaNacimiento(req.getFechaNacimiento() != null ? req.getFechaNacimiento() : sujeto.getFechaNacimiento());
        sujeto.setGenero(req.getGenero() != null ? req.getGenero() : sujeto.getGenero());
        sujeto.setModificadoPor("sistema");
        sujeto.setFechaModificacion(LocalDateTime.now());

        sujetoRepo.save(sujeto);

        if (req.getMatricula() != null) {
            perfil.setMatricula(req.getMatricula());
        }
        if (req.getIdRol() != null) {
            perfil.setIdRol(req.getIdRol());
        }
        if (req.getIdSucursal() != null) {
            perfil.setIdSucursal(req.getIdSucursal());
        }
        if (req.getFechaIngreso() != null) {
            perfil.setFechaIngreso(req.getFechaIngreso());
        }
        perfil.setModificadoPor("sistema");
        perfil.setFechaModificacion(LocalDateTime.now());

        perfilRepo.save(perfil);

        Credenciales cred = credRepo.findBySujeto(sujeto)
                .orElseThrow(() -> new BusinessException("Credenciales no encontradas"));

        if (req.getUsername() != null && !req.getUsername().isBlank() &&
                !Objects.equals(req.getUsername(), cred.getUsername())) {
            if (credRepo.existsByUsername(req.getUsername())) {
                throw new BusinessException("Nombre de usuario ya existe");
            }
            cred.setUsername(req.getUsername());
        }

        if (req.getPassword() != null && !req.getPassword().isBlank()) {
            cred.setPasswordHash(passwordEncoder.encode(req.getPassword()));
            cred.setSalt(UUID.randomUUID().toString());
        }

        credRepo.save(cred);

        Contacto contacto = contactoRepo.findBySujeto(sujeto)
                .stream()
                .findFirst()
                .orElse(new Contacto());

        contacto.setSujeto(sujeto);
        if (req.getCorreo() != null) {
            contacto.setCorreo(req.getCorreo());
        }
        if (req.getTelefono() != null) {
            contacto.setTelefonoCelular(req.getTelefono());
        }
        contacto.setModificadoPor("sistema");
        contacto.setFechaModificacion(LocalDateTime.now());

        contactoRepo.save(contacto);

        return mapCompleto(sujeto);
    }

    // =====================================================
    // DESHABILITAR
    // =====================================================
    @Override
    public void deshabilitarUsuario(Integer rolActual, Integer sucursalActual, Integer id) {
        Sujeto sujeto = sujetoRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado"));

        PerfilLaboral perfil = perfilRepo.findBySujeto(sujeto)
                .orElseThrow(() -> new BusinessException("Perfil laboral no encontrado"));

        validarAccesoUsuario(rolActual, sucursalActual, perfil);

        sujeto.setIdEstatus(0);
        sujeto.setModificadoPor("sistema");
        sujeto.setFechaModificacion(LocalDateTime.now());

        sujetoRepo.save(sujeto);
    }

    // =====================================================
    // MAPEO
    // =====================================================
    private UsuarioResponse mapCompleto(Sujeto sujeto) {
        PerfilLaboral perfil = perfilRepo.findBySujeto(sujeto).orElse(null);
        Credenciales cred = credRepo.findBySujeto(sujeto).orElse(null);
        Contacto contacto = contactoRepo.findBySujeto(sujeto)
                .stream()
                .findFirst()
                .orElse(null);

        return mapToResponse(sujeto, perfil, cred, contacto);
    }

    private UsuarioResponse mapToResponse(Sujeto s, PerfilLaboral p,
                                          Credenciales c, Contacto con) {

        UsuarioResponse r = new UsuarioResponse();

        r.setId(s.getIdSujeto());
        r.setNombre(s.getNombre());
        r.setApellidoPaterno(s.getApellidoPaterno());
        r.setApellidoMaterno(s.getApellidoMaterno());
        r.setCurp(s.getCurp());
        r.setFechaNacimiento(s.getFechaNacimiento());
        r.setGenero(s.getGenero());
        r.setIdEstatus(s.getIdEstatus());
        r.setFechaCreacion(s.getFechaCreacion());
        r.setFechaModificacion(s.getFechaModificacion());

        if (p != null) {
            r.setMatricula(p.getMatricula());
            r.setIdRol(p.getIdRol());
            r.setIdSucursal(p.getIdSucursal());
            r.setFechaIngreso(p.getFechaIngreso());
        }

        if (c != null) {
            r.setUsername(c.getUsername());
        }

        if (con != null) {
            r.setCorreo(con.getCorreo());
            r.setTelefono(con.getTelefonoCelular());
        }

        return r;
    }

    private void validarSolicitudCreacion(Integer rolActual, Integer sucursalActual, UsuarioRequest req) {
        if (rolActual == null) {
            throw new UnauthorizedException("Rol no proporcionado");
        }

        if (req.getIdRol() == null || req.getIdSucursal() == null || req.getUsername() == null || req.getPassword() == null) {
            throw new BadRequestException("Datos incompletos para crear usuario");
        }

        if (Objects.equals(rolActual, Roles.A2_EJECUTIVO)) {
            validarSucursalA2(sucursalActual);
            if (!Objects.equals(req.getIdSucursal(), sucursalActual)) {
                throw new UnauthorizedException("A2 solo puede crear usuarios en su sucursal");
            }
            if (!Roles.esOperativo(req.getIdRol())) {
                throw new UnauthorizedException("A2 no puede crear usuarios administrativos");
            }
        }
    }

    private void validarAccesoUsuario(Integer rolActual, Integer sucursalActual, PerfilLaboral perfilObjetivo) {
        if (rolActual == null) {
            throw new UnauthorizedException("Rol no proporcionado");
        }

        if (Objects.equals(rolActual, Roles.A1_GERENTE)) {
            return;
        }

        if (Objects.equals(rolActual, Roles.A2_EJECUTIVO)) {
            if (!Roles.esOperativo(perfilObjetivo.getIdRol())) {
                throw new UnauthorizedException("A2 no puede acceder a usuarios administrativos");
            }
            validarSucursalA2(sucursalActual);
            if (!Objects.equals(perfilObjetivo.getIdSucursal(), sucursalActual)) {
                throw new UnauthorizedException("A2 solo puede acceder a usuarios de su sucursal");
            }
            return;
        }

        throw new UnauthorizedException("No tiene permiso para esta operación");
    }

    private void validarSucursalA2(Integer sucursalActual) {
        if (sucursalActual == null) {
            throw new BusinessException("Sucursal requerida para A2");
        }
    }
}
