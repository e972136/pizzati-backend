package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.PedidoDetalle;
import com.pizzati.clientes.repository.PedidoDetalleRepository;
import com.pizzati.clientes.services.PedidoDetalleService;
import com.pizzati.clientes.services.ProductoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoDetalleServiceImpl implements PedidoDetalleService {
    private final PedidoDetalleRepository pedidoDetalleRepository;
    private final ProductoService productoService;



    public PedidoDetalleServiceImpl(PedidoDetalleRepository pedidoDetalleRepository, ProductoService productoService) {
        this.pedidoDetalleRepository = pedidoDetalleRepository;
        this.productoService = productoService;
    }

    @Override
    public List<Integer>saveDetallePedido(List<PedidoDetalle> pedidoDetalle) {
        for (PedidoDetalle p:pedidoDetalle
             ) {
            p.setId(0);
        }
        List<PedidoDetalle> save=pedidoDetalleRepository.saveAll(pedidoDetalle);
        pedidoDetalle.forEach(p->productoService.reservarProducto(p.getIdproducto(),p.getCantidad(),p.getCia()));
        return save.stream().map(x->x.getId()).toList();
    }

    @Override
    public List<PedidoDetalle> getDetallesPorPedido(int idpedido, int cia) {
       return pedidoDetalleRepository.findAllByIdpedidoAndCia(idpedido, cia);
    }
}
