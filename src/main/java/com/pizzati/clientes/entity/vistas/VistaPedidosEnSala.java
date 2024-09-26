package com.pizzati.clientes.entity.vistas;

public record VistaPedidosEnSala(
        int cia,
        String ciaStr,
        String fechaPedido,
        String pedidoNumero,
        String cliente,
        String vendedor,
        String total,
        String estado
) {
}
