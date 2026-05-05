package upiicsa.dev.ServicioOptometria.Domain.Constants;

public final class Estatus {
    
    private Estatus() {}

    public static final int ACTIVO = 1;
    public static final int INACTIVO = 2;
    public static final int DESHABILITADO = 3;

    public static boolean esActivo(Integer estatus) {
        return estatus != null && estatus == ACTIVO;
    }

    public static String obtenerNombre(Integer estatus) {
        if (estatus == null) return "DESCONOCIDO";

        return switch (estatus) {
            case ACTIVO -> "Activo";
            case INACTIVO -> "Inactivo";
            case DESHABILITADO -> "Deshabilitado";
            default -> "DESCONOCIDO";
        };
    }
}
