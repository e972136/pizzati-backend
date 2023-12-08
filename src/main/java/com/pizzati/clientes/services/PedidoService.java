package com.pizzati.clientes.services;

import com.pizzati.clientes.utilities.GuardarPedidoObject;
import com.pizzati.clientes.utilities.Para_retrofit;
import com.pizzati.clientes.entity.Pedido;
import org.springframework.http.ResponseEntity;

public interface PedidoService {
    Integer savePedido(Pedido pedido);
    Integer getUltimo();
    GuardarPedidoObject guardarPedido(Para_retrofit para_retrofit);
}
