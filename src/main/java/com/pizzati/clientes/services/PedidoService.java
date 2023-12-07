package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.Para_retrofit;
import com.pizzati.clientes.entity.Pedido;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;

public interface PedidoService {
    Integer savePedido(Pedido pedido);
    Integer getUltimo();
    ResponseEntity<String> guardarPedido(Para_retrofit para_retrofit);
}
