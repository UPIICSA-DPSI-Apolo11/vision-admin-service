package upiicsa.dev.ServicioOptometria.Domain.Services;

import upiicsa.dev.ServicioOptometria.Domain.DTOs.UsuarioRequest;
import upiicsa.dev.ServicioOptometria.Domain.DTOs.UsuarioResponse;
import java.util.List;

public interface UsuarioService {

    UsuarioResponse crearUsuario(Integer rolActual, Integer sucursalActual, UsuarioRequest request);

    List<UsuarioResponse> obtenerUsuarios(Integer rolActual, Integer sucursalActual);

    UsuarioResponse obtenerPorId(Integer rolActual, Integer sucursalActual, Integer id);

    UsuarioResponse modificarUsuario(Integer rolActual, Integer sucursalActual, Integer id, UsuarioRequest request);

    void deshabilitarUsuario(Integer rolActual, Integer sucursalActual, Integer id);
}
