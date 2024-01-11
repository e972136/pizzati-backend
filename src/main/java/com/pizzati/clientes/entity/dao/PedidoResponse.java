package com.pizzati.clientes.entity.dao;

import java.math.BigDecimal;
import java.util.List;

public record PedidoResponse(int id, int numeroorden,String nombrereferencia, String vendedor, String fechaorden, String subtotal, String isv, String total, List<PedidoDetalleResponse> detalle) {

    public record PedidoDetalleResponse(int idproducto,String codigo,BigDecimal cantidad,String preciovendido,String total){};
}
