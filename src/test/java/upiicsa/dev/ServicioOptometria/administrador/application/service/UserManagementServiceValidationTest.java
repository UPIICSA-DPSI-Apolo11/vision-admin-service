package upiicsa.dev.ServicioOptometria.administrador.application.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import upiicsa.dev.ServicioOptometria.administrador.application.port.out.AuditPort;
import upiicsa.dev.ServicioOptometria.administrador.application.port.out.BusinessChecksPort;
import upiicsa.dev.ServicioOptometria.administrador.application.port.out.PasswordHasher;
import upiicsa.dev.ServicioOptometria.administrador.application.port.out.UserPort;
import upiicsa.dev.ServicioOptometria.administrador.domain.exception.ValidationException;
import upiicsa.dev.ServicioOptometria.administrador.domain.model.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class UserManagementServiceValidationTest {
    private final UserPort userPort = mock(UserPort.class);
    private final BusinessChecksPort checksPort = mock(BusinessChecksPort.class);
    private final AuditPort auditPort = mock(AuditPort.class);
    private final PasswordHasher passwordHasher = mock(PasswordHasher.class);
    private final UserManagementService service = new UserManagementService(userPort, checksPort, auditPort, passwordHasher);

    @ParameterizedTest
    @MethodSource("invalidCreateCommands")
    void createRejectsInvalidUserFormats(CreateUserCommand command) {
        assertThrows(ValidationException.class, () -> service.create(adminActor(), command));
        verify(userPort, never()).save(any(), anyString(), anyString());
    }

    @Test
    void updateRejectsWeakPasswordWhenProvided() {
        when(userPort.findById(10)).thenReturn(Optional.of(existingUser()));

        UpdateUserCommand command = new UpdateUserCommand(null, null, null, null, null, null, null, null,
                null, null, null, null, "simple", null, null);

        assertThrows(ValidationException.class, () -> service.update(adminActor(), 10, command));
        verify(userPort, never()).update(anyInt(), any(), any(), anyString());
    }

    private static Stream<Arguments> invalidCreateCommands() {
        return Stream.of(
                Arguments.of(validCommand("Juan2", "Perez", null, "ABCD010101HDFRRR09", "juan@example.com", "5512345678", "juan.perez_1", "Password1!")),
                Arguments.of(validCommand("Juan", "Perez", null, "ABCD010101HDFRRR0", "juan@example.com", "5512345678", "juan.perez_1", "Password1!")),
                Arguments.of(validCommand("Juan", "Perez", null, "ABCD010101HDFRRR09", "correo-invalido", "5512345678", "juan.perez_1", "Password1!")),
                Arguments.of(validCommand("Juan", "Perez", null, "ABCD010101HDFRRR09", "juan@example.com", "551234567", "juan.perez_1", "Password1!")),
                Arguments.of(validCommand("Juan", "Perez", null, "ABCD010101HDFRRR09", "juan@example.com", "5512345678", "juan perez", "Password1!")),
                Arguments.of(validCommand("Juan", "Perez", null, "ABCD010101HDFRRR09", "juan@example.com", "5512345678", "juan#perez", "Password1!")),
                Arguments.of(validCommand("Juan", "Perez", null, "ABCD010101HDFRRR09", "juan@example.com", "5512345678", "juan.perez_1", "password"))
        );
    }

    private static CreateUserCommand validCommand(String nombre, String apellidoPaterno, String apellidoMaterno, String curp,
                                                  String correo, String telefono, String username, String password) {
        return new CreateUserCommand(nombre, apellidoPaterno, apellidoMaterno, curp, LocalDate.of(1990, 1, 1),
                "M", null, null, AdminRole.ASESOR_VENTAS, 1, LocalDate.now(), username, password, correo, telefono);
    }

    private static ActorContext adminActor() {
        return new ActorContext(1, AdminRole.A1_GERENTE, null, "admin", "127.0.0.1");
    }

    private static ManagedUser existingUser() {
        return new ManagedUser(10, "Juan", "Perez", null, "ABCD010101HDFRRR09", LocalDate.of(1990, 1, 1),
                "M", 1, null, AdminRole.ASESOR_VENTAS, 1, LocalDate.now(), "juan.perez_1",
                "juan@example.com", "5512345678", LocalDateTime.now(), null);
    }
}
