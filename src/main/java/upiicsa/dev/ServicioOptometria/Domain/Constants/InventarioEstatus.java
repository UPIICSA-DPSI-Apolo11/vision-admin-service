package upiicsa.dev.ServicioOptometria.Domain.Constants;

public final class InventarioEstatus {
    
    private InventarioEstatus() {}

    public static final int DISPONIBLE = 1;
    public static final int AGOTADO = 2;
    public static final int EN_TRANSITO = 3;

    public static boolean esDisponible(Integer estatus) {
        return estatus != null && estatus == DISPONIBLE;
    }

    public static boolean requiereReposicion(Integer stockActual) {
        return stockActual != null && stockActual <= 5;
    }

    public static String obtenerNombre(Integer estatus) {
        if (estatus == null) return "DESCONOCIDO";

        return switch (estatus) {
            case DISPONIBLE -> "Disponible";
            case AGOTADO -> "Agotado";
            case EN_TRANSITO -> "En tránsito";
            default -> "DESCONOCIDO";
        };
    }
}
