package upiicsa.dev.ServicioOptometria.administrador.infrastructure.security;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;
import upiicsa.dev.ServicioOptometria.administrador.domain.exception.ForbiddenException;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.ActorContext;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.AdminRole;

@Component
public class LimboActorResolver {
    public ActorContext resolve(HttpServletRequest request) {
        try {
            Integer subjectId = integerHeader(request, "X-LIMBO-SUBJECT-ID", integerHeader(request, "X-SUJETO", null));
            Integer roleId = integerHeader(request, "X-LIMBO-ROLE-ID", integerHeader(request, "X-ROL", null));
            Integer branchId = integerHeader(request, "X-LIMBO-BRANCH-ID", integerHeader(request, "X-SUCURSAL", null));
            String username = header(request, "X-LIMBO-USERNAME", header(request, "X-USUARIO", "limbo-pending"));
            if (subjectId == null || roleId == null) {
                throw new ForbiddenException("Contexto LIMBO incompleto: se requiere sujeto y rol");
            }
            return new ActorContext(subjectId, AdminRole.fromId(roleId), branchId, username, request.getRemoteAddr());
        } catch (IllegalArgumentException ex) {
            throw new ForbiddenException(ex.getMessage());
        }
    }

    private Integer integerHeader(HttpServletRequest request, String name, Integer fallback) {
        String value = request.getHeader(name);
        return value == null || value.isBlank() ? fallback : Integer.valueOf(value);
    }

    private String header(HttpServletRequest request, String name, String fallback) {
        String value = request.getHeader(name);
        return value == null || value.isBlank() ? fallback : value;
    }
}
