package upiicsa.dev.ServicioOptometria.Controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import upiicsa.dev.ServicioOptometria.Domain.Models.UsuarioDTO;

@RestController
@RequestMapping("/api/admin")
public class AdmController {
    
    @PostMapping("/usuarios")
    public ResponseEntity<String> crearUsuario(@RequestBody UsuarioDTO usuarioDTO) {
        // TODO: Implementar lógica de creación de usuario
        return ResponseEntity.status(HttpStatus.CREATED).body("Usuario creado exitosamente");
    }
    
    @GetMapping("/usuarios/{id}")
    public ResponseEntity<UsuarioDTO> obtenerUsuario(@PathVariable Long id) {
        // TODO: Implementar lógica para obtener usuario
        return ResponseEntity.ok(new UsuarioDTO());
    }
    
    @PutMapping("/usuarios/{id}")
    public ResponseEntity<String> actualizarUsuario(@PathVariable Long id, @RequestBody UsuarioDTO usuarioDTO) {
        // TODO: Implementar lógica de actualización
        return ResponseEntity.ok("Usuario actualizado exitosamente");
    }
    
    @DeleteMapping("/usuarios/{id}")
    public ResponseEntity<String> eliminarUsuario(@PathVariable Long id) {
        // TODO: Implementar lógica de eliminación
        return ResponseEntity.ok("Usuario eliminado exitosamente");
    }
}
