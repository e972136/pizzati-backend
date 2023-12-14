package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.PedidoDetalle;
import com.pizzati.clientes.repository.PedidoDetalleRepository;
import com.pizzati.clientes.services.PedidoDetalleService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoDetalleServiceImpl implements PedidoDetalleService {
    private final PedidoDetalleRepository pedidoDetalleRepository;

    public PedidoDetalleServiceImpl(PedidoDetalleRepository pedidoDetalleRepository) {
        this.pedidoDetalleRepository = pedidoDetalleRepository;
    }

    @Override
    public List<Integer> saveDetallePedido(List<PedidoDetalle> pedidoDetalle) {
        List<PedidoDetalle> save=pedidoDetalleRepository.saveAll(pedidoDetalle);
        return save.stream().map(x->x.getId()).toList();
    }

    @Override
    public List<PedidoDetalle> getDetallesPorPedido(int idpedido, int cia) {
       return pedidoDetalleRepository.findAllByIdpedidoAndCia(idpedido, cia);
    }
}
