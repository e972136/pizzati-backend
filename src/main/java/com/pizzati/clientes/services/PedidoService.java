package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.Pedido;

public interface PedidoService {
    Integer savePedido(Pedido pedido);
    Integer getUltimo();
}
