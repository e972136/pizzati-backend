package com.pizzati.clientes.entity.dao;

import lombok.AllArgsConstructor;

import java.math.BigDecimal;


public record ProductoSolicitudTh(Integer idProducto,String codigoProducto,String productoDescripcion, Integer cantidad, BigDecimal precioVendido, BigDecimal precioCompra, String obs) {

    public BigDecimal total(){
        return precioVendido.multiply(BigDecimal.valueOf(cantidad));
    }
}
