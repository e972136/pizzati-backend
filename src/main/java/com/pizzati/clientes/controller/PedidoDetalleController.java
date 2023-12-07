package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.PedidoDetalle;
import com.pizzati.clientes.services.PedidoDetalleService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/pedidodetalle")
public class PedidoDetalleController {
    private final PedidoDetalleService service;

    public PedidoDetalleController(PedidoDetalleService service) {
        this.service = service;
    }

    @PostMapping("guardarpedidodetalle")
    public List<Integer> guardarDetallePedido(@RequestBody List<PedidoDetalle> pedidoDetalles){
       return service.saveDetallePedido(pedidoDetalles);
    }

}
