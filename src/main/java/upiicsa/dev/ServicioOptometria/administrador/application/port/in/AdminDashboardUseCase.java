package upiicsa.dev.ServicioOptometria.administrador.application.port.in;

import upiicsa.dev.ServicioOptometria.administrador.domain.model.ActorContext;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.DashboardView;

public interface AdminDashboardUseCase {
    DashboardView getDashboard(ActorContext actor);
}
