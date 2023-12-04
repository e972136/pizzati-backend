package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.Pedido;
import com.pizzati.clientes.entity.PedidoDetalle;
import com.pizzati.clientes.services.PedidoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedido")
public class PedidoController {
    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }
    @PostMapping("/guardarpedido")
    public Integer guardarPedido(@RequestBody Pedido pedido){
        return service.savePedido(pedido);
    }
    @GetMapping("/getUltimo")
    public Integer getUltimo(){
        return service.getUltimo();
    }

}
