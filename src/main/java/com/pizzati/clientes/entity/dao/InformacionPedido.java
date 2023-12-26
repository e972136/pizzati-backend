package com.pizzati.clientes.entity.dao;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
public class InformacionPedido {
    private String nombreCliente;
    private String inlineCheckbox1;
    private Integer idVendedor;
    private Integer tipoCompra;

    private String usuario;
    private String clave;
}
