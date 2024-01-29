package com.pizzati.clientes.entity.dao;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public record AjusteEntradaInventarioDAO(
        Integer id,
        String nDocumento,
        Integer tipo,
        Date createdAt,
        BigDecimal totalCosto,
        int cia,
        int usuarioid,
        int estado,
        String observacion,

        List<AjusteEntradaInventarioDetalleDAO> detalle
) {

    public record AjusteEntradaInventarioDetalleDAO(
            Integer id,
            int idProducto,
            int cantidad,
            Date createdAt,
            BigDecimal costo,
            BigDecimal p1,
            int cia,
            int estado
    ){};
}
