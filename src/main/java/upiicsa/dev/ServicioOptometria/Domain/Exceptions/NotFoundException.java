package upiicsa.dev.ServicioOptometria.Domain.Exceptions;

public class NotFoundException extends RuntimeException {

    public NotFoundException(String message) {
        super(message);
    }
}
