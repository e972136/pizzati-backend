package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.ComprobacionRequest;
import com.pizzati.clientes.entity.ComprobacionResponse;
import com.pizzati.clientes.entity.ComprobanteEntregaYDetalle;
import com.pizzati.clientes.entity.EmpresaEnvio;
import com.pizzati.clientes.entity.vistas.VistaFacturasComprobante;
import com.pizzati.clientes.services.ComprobanteEntregaService;
import com.pizzati.clientes.services.EmpresaEnvioService;
import com.pizzati.clientes.services.VistaFacturasComprobanteService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class VistaFacturasComprobanteController {
    private final VistaFacturasComprobanteService vistaFacturasComprobanteService;
    private final ComprobanteEntregaService comprobanteEntregaService;
    private final EmpresaEnvioService empresaEnvioService;



    public VistaFacturasComprobanteController(VistaFacturasComprobanteService vistaFacturasComprobanteService, ComprobanteEntregaService comprobanteEntregaService, EmpresaEnvioService empresaEnvioService) {
        this.vistaFacturasComprobanteService = vistaFacturasComprobanteService;
        this.comprobanteEntregaService = comprobanteEntregaService;
        this.empresaEnvioService = empresaEnvioService;
    }
    @GetMapping("vistafacturascomprobante/obtenerfacturacomprobante")
    List<VistaFacturasComprobante> obtenerfacturacomprobante(@RequestParam int id, @RequestParam int cia){
        return vistaFacturasComprobanteService.findAllByIdfacturaAndCia(id,cia)==null ? new ArrayList<>() : vistaFacturasComprobanteService.findAllByIdfacturaAndCia(id,cia);
    }
    @PostMapping("vistafacturascomprobante/guardar")
    Integer guardarComprobante(@RequestBody ComprobanteEntregaYDetalle comprobanteEntregaYDetalle){
        return comprobanteEntregaService.guardarComprobanteDetalle(comprobanteEntregaYDetalle.getComprobanteEntrega(),comprobanteEntregaYDetalle.getComprobanteEntregaDetalle());
    }
    @PostMapping("vistafacturascomprobante/comprobar")
    ComprobacionResponse comprobar(@RequestBody ComprobacionRequest comprobacionRequest){
        System.out.println("hola");
        return comprobanteEntregaService.comprobar(comprobacionRequest);
    }
    @GetMapping("vistafacturascomprobante/obtenerempresaenvio")
    List<EmpresaEnvio> obtenerempresaenvio(@RequestParam int cia){
        return empresaEnvioService.findAllByCia(cia);
    }
}
