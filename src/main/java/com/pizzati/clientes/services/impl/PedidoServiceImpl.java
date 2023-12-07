package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.Para_retrofit;
import com.pizzati.clientes.entity.Pedido;
import com.pizzati.clientes.entity.PedidoDetalle;
import com.pizzati.clientes.entity.vistas.VistaClientesSaldo;
import com.pizzati.clientes.entity.vistas.VistaProductosDisponibles;
import com.pizzati.clientes.repository.PedidoRepository;
import com.pizzati.clientes.services.ClientesService;
import com.pizzati.clientes.services.PedidoDetalleService;
import com.pizzati.clientes.services.PedidoService;
import com.pizzati.clientes.services.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PedidoServiceImpl implements PedidoService {
    private final PedidoRepository pedidoRepository;
    private final ProductoService productoService;
    private final PedidoDetalleService pedidoDetalleService;
    private final ClientesService clientesService;



    public PedidoServiceImpl(PedidoRepository pedidoRepository, ProductoService productoService, PedidoDetalleService pedidoDetalleService, ClientesService clientesService) {
        this.pedidoRepository = pedidoRepository;
        this.productoService = productoService;
        this.pedidoDetalleService = pedidoDetalleService;

        this.clientesService = clientesService;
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

    @Override
    public ResponseEntity<String> guardarPedido(Para_retrofit para_retrofit) {
        Para_retrofit p = para_retrofit;
        Pedido pedido = p.getPedido();
        Long clienteid=Long.parseLong(""+pedido.getIdcliente());
        VistaClientesSaldo vcs=clientesService.obtenerclienteporid(clienteid).get();
        if((vcs.getLimite().doubleValue()-vcs.getSaldoActual().doubleValue())<pedido.getTotal().doubleValue()){
            Double excendencia=pedido.getTotal().doubleValue()-(vcs.getLimite().doubleValue()-vcs.getSaldoActual().doubleValue());
            return ResponseEntity.ok("No se puede enviar este pedido; el límite de crédito se excedió por: "+excendencia);
        }
        List<PedidoDetalle> pedidoDetalle = p.getPedidoDetalle();
        List<VistaProductosDisponibles> vistaProductosDisponibles = productoService.findAllByCia(pedido.getCia());
        List<VistaProductosDisponibles> collect = vistaProductosDisponibles.stream().filter(c -> {
            for (PedidoDetalle pd : pedidoDetalle) {
                if (pd.getIdproducto() == c.getId()) {
                    return true;
                }
            }
            return false;
        }).collect(Collectors.toList());
        System.err.println("la lista grande mide: " + collect.size());
        if (collect.size() == 0) {
            return ResponseEntity.ok("No hay existencia de ningun producto de los solicitados");
        }
        if (collect.size() != pedidoDetalle.size()) {
            String codigos = "No hay existencia suficiente de los siguientes códigos\n";
            for (int i = 0; i < pedidoDetalle.size(); i++) {
                boolean bandera = false;
                for (int j = 0; j < collect.size(); j++) {
                    if (pedidoDetalle.get(i).getIdproducto() == collect.get(j).getId()) {
                        bandera = true;
                        if (pedidoDetalle.get(i).getCantidad().doubleValue() > collect.get(j).getExistenciatotal()) {
                            codigos += collect.get(j).getCodigo() + ", solo hay: " + collect.get(j).getExistenciatotal() + "\n";
                        }
                    }
                }
                if (bandera == false) {
                    codigos += productoService.findById(pedidoDetalle.get(i).getIdproducto()).getCodigo()+", no hay existencia\n";
                }
            }
            return ResponseEntity.ok(codigos);
        }
        int ultimo = getUltimo();
        pedido.setNumeroorden(ultimo);
        Integer integer = savePedido(pedido);
        for (PedidoDetalle pd : pedidoDetalle) {
            pd.setIdpedido(integer);
            pd.setFechadetalle(new Date());
        }
        pedidoDetalleService.saveDetallePedido(pedidoDetalle);
        for (PedidoDetalle pd : pedidoDetalle) {
            productoService.reservarProducto(pd.getIdproducto(), pd.getCantidad(), pd.getCia());
        }
        String x = "ok";
        return ResponseEntity.ok(x);

    }
}
