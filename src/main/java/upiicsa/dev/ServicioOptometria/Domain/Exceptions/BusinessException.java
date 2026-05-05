package upiicsa.dev.ServicioOptometria.Domain.Exceptions;

public class BusinessException extends RuntimeException{
    
    public BusinessException(String message) {
        super(message);
    }
}
