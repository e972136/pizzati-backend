package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.dao.VendedorResponse;
import com.pizzati.clientes.services.VendedorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vendedor")
@CrossOrigin
public class VendedoresController {

    private final VendedorService vendedorService;

    public VendedoresController(VendedorService vendedorService) {
        this.vendedorService = vendedorService;
    }

    @GetMapping(value = "/all",produces = "application/json")
    List<VendedorResponse> getAllVendedores(
            @RequestParam int cia
    ){
        return vendedorService.findAllByCia(cia).stream().map(v->new VendedorResponse(v.getId(),v.getNombreVendedor(),v.getTipoComision(),v.getCia())).toList();
    }
}
