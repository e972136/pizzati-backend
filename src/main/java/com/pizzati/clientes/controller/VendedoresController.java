package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.dao.VendedorResponse;
import com.pizzati.clientes.entity.vistas.VistaVentasxvendedorxmesxgira;
import com.pizzati.clientes.services.VendedorService;
import com.pizzati.clientes.services.VistaVentasxvendedoresxmesxgiraService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vendedor")
@CrossOrigin
public class VendedoresController {

    private final VendedorService vendedorService;
    private final VistaVentasxvendedoresxmesxgiraService vistaVentasxvendedoresxmesxgiraService;

    public VendedoresController(VendedorService vendedorService, VistaVentasxvendedoresxmesxgiraService vistaVentasxvendedoresxmesxgiraService) {
        this.vendedorService = vendedorService;
        this.vistaVentasxvendedoresxmesxgiraService = vistaVentasxvendedoresxmesxgiraService;
    }

    @GetMapping(value = "/all",produces = "application/json")
    List<VendedorResponse> getAllVendedores(
            @RequestParam int cia
    ){
        return vendedorService.findAllByCia(cia).stream().map(v->new VendedorResponse(v.getId(),v.getNombreVendedor(),v.getTipoComision(),v.getCia())).toList();
    }

    @GetMapping(value = "/getvistaventasvendedores",produces = "application/json")
    ResponseEntity<VistaVentasxvendedorxmesxgira> getVistaVentasVendedores(
            @RequestParam int id,@RequestParam int cia
    ){
        return ResponseEntity.ok(vistaVentasxvendedoresxmesxgiraService.findByIdAndCia(id,cia));
    }

}
