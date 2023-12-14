package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.PedidoDetalle;

import java.util.List;

public interface PedidoDetalleService {
    List<Integer> saveDetallePedido(List<PedidoDetalle> pedidoDetalle);
    List<PedidoDetalle> getDetallesPorPedido(int idpedido, int cia);
}
