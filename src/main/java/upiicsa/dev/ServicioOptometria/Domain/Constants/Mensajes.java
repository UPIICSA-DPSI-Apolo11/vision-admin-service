package upiicsa.dev.ServicioOptometria.Domain.Constants;

public final class Mensajes {
  
    private Mensajes() {}

    // ============================================
    // SEGURIDAD
    // ============================================
    public static final String ACCESO_DENEGADO = "Acceso denegado";
    public static final String ROL_NO_AUTORIZADO = "No tienes permisos para esta acción";

    // ============================================
    // USUARIOS
    // ============================================
    public static final String USUARIO_CREADO = "Usuario creado correctamente";
    public static final String USUARIO_ACTUALIZADO = "Usuario actualizado correctamente";
    public static final String USUARIO_DESHABILITADO = "Usuario deshabilitado correctamente";
    public static final String USUARIO_NO_ENCONTRADO = "Usuario no encontrado";

    public static final String A2_NO_PUEDE_CREAR_ADMIN = 
        "El Ejecutivo no puede crear usuarios administrativos";

    public static final String A2_NO_PUEDE_MODIFICAR_ADMIN = 
        "El Ejecutivo no puede modificar usuarios administrativos";

    // ============================================
    // INVENTARIO
    // ============================================
    public static final String STOCK_BAJO = "Producto con bajo stock";  
}
