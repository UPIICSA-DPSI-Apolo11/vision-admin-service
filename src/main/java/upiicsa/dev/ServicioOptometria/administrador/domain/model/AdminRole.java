package upiicsa.dev.ServicioOptometria.administrador.domain.model;

import java.util.Arrays;

public enum AdminRole {
    A1_GERENTE(1, "A1", "Gerente"),
    A2_ENCARGADO(2, "A2", "Encargado de Sucursal"),
    ASESOR_VENTAS(3, "ASESOR", "Asesor de Ventas"),
    OPTOMETRISTA(4, "OPTOMETRISTA", "Optometrista"),
    TECNICO_TALLER(5, "TECNICO", "Tecnico de Taller");

    private final int id;
    private final String code;
    private final String label;

    AdminRole(int id, String code, String label) {
        this.id = id;
        this.code = code;
        this.label = label;
    }

    public int id() {
        return id;
    }

    public String code() {
        return code;
    }

    public String label() {
        return label;
    }

    public boolean isAdministrator() {
        return this == A1_GERENTE || this == A2_ENCARGADO;
    }

    public boolean isOperational() {
        return this == ASESOR_VENTAS || this == OPTOMETRISTA || this == TECNICO_TALLER;
    }

    public static AdminRole fromId(Integer id) {
        if (id == null) {
            throw new IllegalArgumentException("Rol requerido");
        }
        return Arrays.stream(values())
                .filter(role -> role.id == id)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Rol no reconocido: " + id));
    }
}
