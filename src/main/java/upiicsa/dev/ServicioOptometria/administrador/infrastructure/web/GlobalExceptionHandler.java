package upiicsa.dev.ServicioOptometria.administrador.infrastructure.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import upiicsa.dev.ServicioOptometria.administrador.domain.exception.*;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ForbiddenException.class)
    ResponseEntity<ApiError> forbidden(RuntimeException ex) {
        return error(HttpStatus.FORBIDDEN, ex);
    }

    @ExceptionHandler(NotFoundException.class)
    ResponseEntity<ApiError> notFound(RuntimeException ex) {
        return error(HttpStatus.NOT_FOUND, ex);
    }

    @ExceptionHandler({BusinessRuleException.class, ValidationException.class, IllegalArgumentException.class})
    ResponseEntity<ApiError> badRequest(RuntimeException ex) {
        return error(HttpStatus.BAD_REQUEST, ex);
    }

    private ResponseEntity<ApiError> error(HttpStatus status, RuntimeException ex) {
        return ResponseEntity.status(status).body(new ApiError(status.value(), ex.getMessage(), LocalDateTime.now()));
    }

    public record ApiError(int status, String message, LocalDateTime timestamp) {
    }
}
