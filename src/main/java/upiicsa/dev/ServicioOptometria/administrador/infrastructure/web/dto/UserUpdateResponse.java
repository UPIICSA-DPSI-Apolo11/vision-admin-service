package upiicsa.dev.ServicioOptometria.administrador.infrastructure.web.dto;

public record UserUpdateResponse(
        String message,
        UserResponse usuario
) {
    public static UserUpdateResponse success(UserResponse usuario) {
        return new UserUpdateResponse("Usuario actualizado correctamente", usuario);
    }
}
