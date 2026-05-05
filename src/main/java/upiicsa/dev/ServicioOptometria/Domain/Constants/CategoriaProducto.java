package upiicsa.dev.ServicioOptometria.Domain.Constants;

public final class CategoriaProducto {

    private CategoriaProducto() {}

    public static final String ARMAZON = "Armazon";
    public static final String MICA = "Mica";
    public static final String LENTE_CONTACTO = "Lente_Contacto";
    public static final String ACCESORIO = "Accesorio";
    public static final String GOTA_LUBRICANTE = "Gota_Lubricante";

    public static boolean esValida(String categoria) {
        if (categoria == null) return false;

        return categoria.equals(ARMAZON) ||
               categoria.equals(MICA) ||
               categoria.equals(LENTE_CONTACTO) ||
               categoria.equals(ACCESORIO) ||
               categoria.equals(GOTA_LUBRICANTE);
    }
}
