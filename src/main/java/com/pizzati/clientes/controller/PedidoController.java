package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.vistas.VistaEstadoPedido;
import com.pizzati.clientes.entity.vistas.VistaEstadoPedidoDetalle;
import com.pizzati.clientes.utilities.GuardarPedidoObject;
import com.pizzati.clientes.utilities.Para_retrofit;
import com.pizzati.clientes.services.PedidoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedido")
public class PedidoController {
    private final PedidoService pedidoService;


    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;

    }


    @PostMapping("/guardarpedido")
    public GuardarPedidoObject guardarPedido(@RequestBody Para_retrofit para_retrofit) {
        System.out.println(para_retrofit.getPedido().toString());
            para_retrofit.getPedido().setId(0);
            return pedidoService.guardarPedido(para_retrofit);
    }
    @GetMapping("/estadopedido")
    public List<VistaEstadoPedido> EstadoPedido(@RequestParam int cia, @RequestParam int usuario){
        return pedidoService.getEstadoPedido(cia,usuario);
    }
    @GetMapping("/pedidochequeo")
    public List<VistaEstadoPedido> PedidoChequeo(@RequestParam int cia) {
        System.out.println("hello me usan");
        return pedidoService.PedidoChequeo(cia).stream().filter(c -> c.getEstado().equals("EN ESPERA")).toList();
    }
    @GetMapping("/estadopedidodetalle")
    public List<VistaEstadoPedidoDetalle> EstadoPedidoDetalle(@RequestParam int idpedido, @RequestParam int cia){
        return pedidoService.getEstadoPedidoDetalle(idpedido,cia);
    }
}
