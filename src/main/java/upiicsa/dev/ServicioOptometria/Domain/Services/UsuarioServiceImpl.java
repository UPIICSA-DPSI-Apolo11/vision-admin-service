package upiicsa.dev.ServicioOptometria.Domain.Services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import upiicsa.dev.ServicioOptometria.Domain.DTOs.UsuarioRequest;
import upiicsa.dev.ServicioOptometria.Domain.DTOs.UsuarioResponse;
import upiicsa.dev.ServicioOptometria.Domain.Models.*;
import upiicsa.dev.ServicioOptometria.Domain.Repositories.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final SujetoRepository sujetoRepo;
    private final PerfilLaboralRepository perfilRepo;
    private final CredencialesRepository credRepo;
    private final ContactoRepository contactoRepo;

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
    public UsuarioResponse crearUsuario(UsuarioRequest req) {

        // 1. SUJETO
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

        // 2. PERFIL LABORAL
        PerfilLaboral perfil = new PerfilLaboral();
        perfil.setSujeto(sujeto);
        perfil.setMatricula(req.getMatricula());
        perfil.setIdRol(req.getIdRol());
        perfil.setIdSucursal(req.getIdSucursal());
        perfil.setFechaIngreso(req.getFechaIngreso());

        perfilRepo.save(perfil);

        // 3. CREDENCIALES
        Credenciales cred = new Credenciales();
        cred.setSujeto(sujeto);
        cred.setUsername(req.getUsername());
        cred.setPasswordHash(req.getPassword()); // luego encripta
        cred.setSalt("salt-demo");

        credRepo.save(cred);

        // 4. CONTACTO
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
    public List<UsuarioResponse> obtenerUsuarios() {
        return sujetoRepo.findAll().stream()
                .map(this::mapCompleto)
                .collect(Collectors.toList());
    }

    // =====================================================
    // OBTENER POR ID
    // =====================================================
    @Override
    public UsuarioResponse obtenerPorId(Integer id) {
        Sujeto sujeto = sujetoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return mapCompleto(sujeto);
    }

    // =====================================================
    // MODIFICAR
    // =====================================================
    @Override
    @Transactional
    public UsuarioResponse modificarUsuario(Integer id, UsuarioRequest req) {

        Sujeto sujeto = sujetoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        sujeto.setNombre(req.getNombre());
        sujeto.setApellidoPaterno(req.getApellidoPaterno());

        sujetoRepo.save(sujeto);

        return mapCompleto(sujeto);
    }

    // =====================================================
    // DESHABILITAR
    // =====================================================
    @Override
    public void deshabilitarUsuario(Integer id) {
        Sujeto sujeto = sujetoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        sujeto.setIdEstatus(0);
        sujetoRepo.save(sujeto);
    }

    // =====================================================
    // MAPEO
    // =====================================================
    private UsuarioResponse mapCompleto(Sujeto sujeto) {

    PerfilLaboral perfil = perfilRepo.findBySujeto(sujeto).orElse(null);

    Credenciales cred = credRepo.findBySujeto(sujeto).orElse(null);

    //Contacto es LISTA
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
        r.setCurp(s.getCurp());

        if (p != null) {
            r.setIdRol(p.getIdRol());
        }

        if (c != null) {
            r.setUsername(c.getUsername());
        }

        if (con != null) {
            r.setCorreo(con.getCorreo());
        }

        return r;
    }
}
