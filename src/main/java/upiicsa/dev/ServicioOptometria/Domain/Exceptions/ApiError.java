package upiicsa.dev.ServicioOptometria.Domain.Exceptions;

import java.time.LocalDateTime;

public class ApiError {
    
    private String mensaje;
    private int status;
    private LocalDateTime timestamp;
    private String path;

    public ApiError(String mensaje, int status, String path) {
        this.mensaje = mensaje;
        this.status = status;
        this.path = path;
        this.timestamp = LocalDateTime.now();
    }

    // Getters

    public String getMensaje() {
        return mensaje;
    }

    public int getStatus() {
        return status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getPath() {
        return path;
    }
}
