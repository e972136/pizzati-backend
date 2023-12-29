package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.dao.FacturaResponse;
import com.pizzati.clientes.entity.vistas.VistaFacturasPendientes;
import com.pizzati.clientes.services.FacturaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/factura")
public class FacturaController {
    private final FacturaService facturaService;

    public FacturaController(FacturaService facturaService) {
        this.facturaService = facturaService;
    }

    @GetMapping(value = "/factruas_por_cliente",produces = "application/json")
    List<FacturaResponse> facturasPorCliente(
            @RequestParam Long idCliente
    ){
        return facturaService.findAllByIdClienteOrderByFechafacturaDesc(idCliente);
    }
    @GetMapping("/facturaspendientes")
    List<VistaFacturasPendientes> facturaspendientes(@RequestParam int idcliente){
        return facturaService.findAllByIdcliente(idcliente);
    }

}
