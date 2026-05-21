package upiicsa.dev.ServicioOptometria.administrador.domain.model;

public enum UserCategory {
    ADMINISTRADOR,
    ASESOR,
    OPTOMETRISTA,
    TECNICO;

    public static UserCategory fromRole(AdminRole role) {
        return switch (role) {
            case A1_GERENTE, A2_ENCARGADO -> ADMINISTRADOR;
            case ASESOR_VENTAS -> ASESOR;
            case OPTOMETRISTA -> OPTOMETRISTA;
            case TECNICO_TALLER -> TECNICO;
        };
    }
}
