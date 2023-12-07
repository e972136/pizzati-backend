package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.Para_retrofit;
import com.pizzati.clientes.entity.Pedido;
import com.pizzati.clientes.entity.PedidoDetalle;
import com.pizzati.clientes.entity.vistas.VistaClientesSaldo;
import com.pizzati.clientes.entity.vistas.VistaProductosDisponibles;
import com.pizzati.clientes.services.ClientesService;
import com.pizzati.clientes.services.PedidoDetalleService;
import com.pizzati.clientes.services.PedidoService;
import com.pizzati.clientes.services.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/pedido")
public class PedidoController {
    private final PedidoService pedidoService;


    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;

    }


    @PostMapping("/guardarpedido")
    public ResponseEntity<String> guardarPedido(@RequestBody Para_retrofit para_retrofit) {
            return pedidoService.guardarPedido(para_retrofit);
    }


}
