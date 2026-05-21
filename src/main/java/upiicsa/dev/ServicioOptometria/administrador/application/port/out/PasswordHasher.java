package upiicsa.dev.ServicioOptometria.administrador.application.port.out;

public interface PasswordHasher {
    String hash(String rawPassword);
}
