package com.pizzati.clientes.controller;

import com.pizzati.clientes.utilities.GuardarPedidoObject;
import com.pizzati.clientes.utilities.Para_retrofit;
import com.pizzati.clientes.services.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pedido")
public class PedidoController {
    private final PedidoService pedidoService;


    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;

    }


    @PostMapping("/guardarpedido")
    public GuardarPedidoObject guardarPedido(@RequestBody Para_retrofit para_retrofit) {
            return pedidoService.guardarPedido(para_retrofit);
    }


}
