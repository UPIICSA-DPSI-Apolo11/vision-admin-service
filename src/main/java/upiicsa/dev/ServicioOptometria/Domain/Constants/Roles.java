package upiicsa.dev.ServicioOptometria.Domain.Constants;

public final class Roles {
   
    private Roles() {} // Evita instanciación

    public static final int A1_GERENTE = 1;
    public static final int A2_EJECUTIVO = 2;

    public static final int ASESOR_VENTAS = 3;
    public static final int OPTOMETRISTA = 4;
    public static final int TECNICO_BISELADO = 5;

    // ============================================
    // VALIDACIONES
    // ============================================

    public static boolean esAdministrador(Integer rol) {
        return rol != null && (rol == A1_GERENTE || rol == A2_EJECUTIVO);
    }

    public static boolean esOperativo(Integer rol) {
        return rol != null && (
                rol == ASESOR_VENTAS ||
                rol == OPTOMETRISTA ||
                rol == TECNICO_BISELADO
        );
    }

    public static boolean puedeGestionarUsuarios(Integer rol) {
        return esAdministrador(rol);
    }

    public static boolean puedeCrearRol(Integer rolActual, Integer rolNuevo) {
        if (rolActual == null || rolNuevo == null) return false;

        // A1 puede todo
        if (rolActual == A1_GERENTE) return true;

        // A2 solo operativos
        if (rolActual == A2_EJECUTIVO) {
            return esOperativo(rolNuevo);
        }

        return false;
    }

    public static String obtenerNombreRol(Integer rol) {
        if (rol == null) return "DESCONOCIDO";

        return switch (rol) {
            case A1_GERENTE -> "Gerente";
            case A2_EJECUTIVO -> "Ejecutivo de Sucursal";
            case ASESOR_VENTAS -> "Asesor de Ventas";
            case OPTOMETRISTA -> "Optometrista";
            case TECNICO_BISELADO -> "Técnico Biselado";
            default -> "DESCONOCIDO";
        };
    } 
}
