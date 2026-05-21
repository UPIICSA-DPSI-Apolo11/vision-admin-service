package upiicsa.dev.ServicioOptometria.administrador.domain.model;

import java.math.BigDecimal;

public record InventoryItem(
        Integer idInventario,
        Integer idProducto,
        String codigoFolio,
        String nombreModelo,
        String marca,
        String categoria,
        BigDecimal precioVenta,
        Integer stockActual,
        Integer stockMinimo,
        String ubicacion,
        String estado
) {
}
