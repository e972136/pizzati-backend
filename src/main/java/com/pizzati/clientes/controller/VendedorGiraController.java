package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.dao.VendedorGiraResponse;
import com.pizzati.clientes.services.BancoService;
import com.pizzati.clientes.services.VendedorGiraService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("vendedorgira")
public class VendedorGiraController {
    private final VendedorGiraService vendedorGiraService;

    public VendedorGiraController(VendedorGiraService vendedorGiraService) {

        this.vendedorGiraService = vendedorGiraService;
    }

    @GetMapping("/getvendedorgira")
    public List<VendedorGiraResponse> getVendedorGira(int cia,int idvendedor){
        return vendedorGiraService.findAllByCiaAndIdvendedor(cia,idvendedor);
    }

}
