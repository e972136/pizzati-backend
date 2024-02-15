package com.pizzati.clientes.entity.dao;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public record AjusteEntradaInventarioRequest(
        int cia,
        int usuarioid,
        String observacion,
        Integer tipoAjuste,
        List<AjusteEntradaInventarioDetalleRequest> detalle
) {
    public record AjusteEntradaInventarioDetalleRequest(
            int idProducto,
            int cantidad,
            BigDecimal costo,
            BigDecimal p1,
            String obs
    ){}
}
