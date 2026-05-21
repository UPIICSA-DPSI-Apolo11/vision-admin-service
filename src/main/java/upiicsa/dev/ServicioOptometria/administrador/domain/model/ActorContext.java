package upiicsa.dev.ServicioOptometria.administrador.domain.model;

public record ActorContext(
        Integer subjectId,
        AdminRole role,
        Integer branchId,
        String username,
        String sourceIp
) {
    public boolean isA1() {
        return role == AdminRole.A1_GERENTE;
    }

    public boolean isA2() {
        return role == AdminRole.A2_ENCARGADO;
    }
}
