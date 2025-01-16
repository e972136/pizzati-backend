package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.ChequeoBodegaChequeoBodegaDetalle;
import com.pizzati.clientes.entity.vistas.VistaPedidosChequeo;
import com.pizzati.clientes.services.ChequeoBodegaService;
import com.pizzati.clientes.services.VistaPedidosChequeoService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class VistaPedidosChequeoController {
    private final VistaPedidosChequeoService vistaPedidosChequeoService;
    private final ChequeoBodegaService chequeoBodegaService;

    public VistaPedidosChequeoController(VistaPedidosChequeoService vistaPedidosChequeoService, ChequeoBodegaService chequeoBodegaService) {
        this.vistaPedidosChequeoService = vistaPedidosChequeoService;
        this.chequeoBodegaService = chequeoBodegaService;
    }
    @GetMapping("vistapedidoschequeo/obtenerpedidochequeo")
    List<VistaPedidosChequeo> obtenerpedidochequeo(@RequestParam int id, @RequestParam int cia){
        System.out.println("llego");
        return vistaPedidosChequeoService.findAllByIdordenAndCia(id,cia)==null ? new ArrayList<>() : vistaPedidosChequeoService.findAllByIdordenAndCia(id,cia);
    }
    @PostMapping("vistapedidoschequeo/guardar")
    Integer guardarChequeo(@RequestBody ChequeoBodegaChequeoBodegaDetalle chequeoBodegaChequeoBodegaDetalle){
        return chequeoBodegaService.guardarChequeoDetalle(chequeoBodegaChequeoBodegaDetalle.getChequeoBodega(),chequeoBodegaChequeoBodegaDetalle.getChequeoBodegaDetalle());
    }


}