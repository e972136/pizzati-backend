package com.pizzati.clientes.entity.dao;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
public class InformacionPedidoSucursal {
    private String nombreCliente;
    private String numeroFactura;
    private String condicionpago;
    private Integer idVendedor;
    private Integer tipoCompra;

    private String usuario;
    private String clave;
}
