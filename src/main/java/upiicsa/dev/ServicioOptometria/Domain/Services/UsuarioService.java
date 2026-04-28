package upiicsa.dev.ServicioOptometria.Domain.Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upiicsa.dev.ServicioOptometria.Domain.Models.Usuario;
import upiicsa.dev.ServicioOptometria.Domain.Repositories.UsuarioRepository;

import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Lógica para crear usuario
    public Usuario crearUsuario(Usuario nuevoUsuario, String rolSolicitante) throws Exception {
        if (rolSolicitante.equals("A2")) {
            // A2 no puede crear A1 ni otros A2
            if (nuevoUsuario.getRol().equals("A1") || nuevoUsuario.getRol().equals("A2")) {
                throw new Exception("Error 403: El Ejecutivo de Sucursal no puede crear roles administrativos.");
            }
        }
        return usuarioRepository.save(nuevoUsuario);
    }

    // Lógica para deshabilitar usuario
    public Usuario deshabilitarUsuario(Long idTarget, String rolSolicitante) throws Exception {
        Optional<Usuario> usuario = usuarioRepository.findById(idTarget);
        
        if (usuario.isPresent()) {
            Usuario target = usuario.get();
            
            // Regla de oro: A2 no puede modificar/deshabilitar a A1
            if (rolSolicitante.equals("A2") && target.getRol().equals("A1")) {
                throw new Exception("Error 403: Permisos insuficientes para modificar a un Gerente.");
            }
            
            target.setActivo(false);
            return usuarioRepository.save(target);
        }
        throw new Exception("Error 404: Usuario no encontrado.");
    }
}
