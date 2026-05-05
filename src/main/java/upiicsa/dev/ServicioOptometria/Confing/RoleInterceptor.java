package upiicsa.dev.ServicioOptometria.Confing;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;
import upiicsa.dev.ServicioOptometria.Domain.Constants.Roles;

public class RoleInterceptor implements HandlerInterceptor {

    @SuppressWarnings("null")
    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        String rolHeader = request.getHeader("X-ROL");

        if (rolHeader == null) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().write("Rol no proporcionado");
            return false;
        }

        int rol = Integer.parseInt(rolHeader);

        String uri = request.getRequestURI();

        // Restricción Dashboard A1
        if (uri.contains("/dashboard/a1") && rol != Roles.A1_GERENTE) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().write("Acceso solo para A1");
            return false;
        }

        // Restricción Dashboard A2
        if (uri.contains("/dashboard/a2") && rol != Roles.A2_EJECUTIVO) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().write("Acceso solo para A2");
            return false;
        }

        return true;
    }
}
