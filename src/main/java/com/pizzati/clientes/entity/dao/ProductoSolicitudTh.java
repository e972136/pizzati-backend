package com.pizzati.clientes.entity.dao;

import lombok.AllArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;

import static java.util.Objects.isNull;


public record ProductoSolicitudTh (
        Integer idProducto,
        String codigoProducto,
        String productoDescripcion,
        Integer cantidad,
        String precio1,
        String precio2,
        String precio3,
        String precio4,
        String precio5,
        Integer precioElegido,
        BigDecimal precioVendido,

        BigDecimal precioCompra,
        Boolean observacionObligatoria,
        String obs,
        String precioDiferente
)implements Serializable {

    public BigDecimal total(){
        if(isNull(precioVendido)){
            return BigDecimal.ZERO.setScale(2);
        }
        return precioVendido.multiply(BigDecimal.valueOf(cantidad)).setScale(2, RoundingMode.CEILING);
    }
}
