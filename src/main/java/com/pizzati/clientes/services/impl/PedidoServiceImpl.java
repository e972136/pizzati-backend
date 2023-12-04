package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.Pedido;
import com.pizzati.clientes.repository.PedidoRepository;
import com.pizzati.clientes.services.PedidoService;
import org.springframework.stereotype.Service;

@Service
public class PedidoServiceImpl implements PedidoService {
    private final PedidoRepository pedidoRepository;

    public PedidoServiceImpl(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    @Override
    public Integer savePedido(Pedido pedido) {
        Pedido save=pedidoRepository.save(pedido);
        return save.getId();
    }

    @Override
    public Integer getUltimo() {
        return pedidoRepository.maxvalue();
    }
}
