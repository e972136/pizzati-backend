package com.pizzati.clientes.utilities;

import com.pizzati.clientes.entity.Pedido;
import com.pizzati.clientes.entity.PedidoDetalle;

import java.util.List;

public class Para_retrofit {
    Pedido pedido;
    List<PedidoDetalle> pedidoDetalle;

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public List<PedidoDetalle> getPedidoDetalle() {
        return pedidoDetalle;
    }

    public void setPedidoDetalle(List<PedidoDetalle> pedidoDetalle) {
        this.pedidoDetalle = pedidoDetalle;
    }

    public Para_retrofit(Pedido pedido, List<PedidoDetalle> pedidoDetalle) {
        this.pedido = pedido;
        this.pedidoDetalle = pedidoDetalle;
    }

    public Para_retrofit() {
    }
}
