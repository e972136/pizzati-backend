package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.PedidoDetalle;
import com.pizzati.clientes.services.PedidoDetalleService;
import org.springframework.web.bind.annotation.*;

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
    @GetMapping("/estadodetallepedido")
    public List<PedidoDetalle> getPedidoDetalle(@RequestParam int idpedido, @RequestParam int cia){
        return service.getDetallesPorPedido(idpedido,cia);
    }

}
