package upiicsa.dev.ServicioOptometria.Domain.Services;

import upiicsa.dev.ServicioOptometria.Domain.DTOs.UsuarioRequest;
import upiicsa.dev.ServicioOptometria.Domain.DTOs.UsuarioResponse;
import java.util.List;

public interface UsuarioService {

    UsuarioResponse crearUsuario(UsuarioRequest request);

    List<UsuarioResponse> obtenerUsuarios();

    UsuarioResponse obtenerPorId(Integer id);

    UsuarioResponse modificarUsuario(Integer id, UsuarioRequest request);

    void deshabilitarUsuario(Integer id);
}
