package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.dao.FacturaResponse;
import com.pizzati.clientes.entity.vistas.VistaFacturasPendientes;
import com.pizzati.clientes.entity.vistas.VistaRecibos;
import com.pizzati.clientes.services.FacturaService;
import com.pizzati.clientes.services.VistaReciboService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/factura")
public class FacturaController {
    private final FacturaService facturaService;
    private final VistaReciboService vistaReciboService;

    public FacturaController(FacturaService facturaService, VistaReciboService vistaReciboService) {
        this.facturaService = facturaService;
        this.vistaReciboService = vistaReciboService;
    }

    @GetMapping(value = "/factruas_por_cliente",produces = "application/json")
    List<FacturaResponse> facturasPorCliente(
            @RequestParam Long idCliente
    ){
        return facturaService.findAllByIdClienteOrderByFechafacturaDesc(idCliente).stream().filter(facturaResponse -> facturaResponse.getEstado()!=0).toList();
    }
    @GetMapping("/facturaspendientes")
    List<VistaFacturasPendientes> facturaspendientes(@RequestParam int idcliente){
        return facturaService.findAllByIdcliente(idcliente);
    }
    @GetMapping("/facturasrecibo")
    List<VistaRecibos> facturasrecibo(@RequestParam int cia,@RequestParam int idfactura){
        return vistaReciboService.findAllByCiaAndIdfactura(cia,idfactura);
    }

}
