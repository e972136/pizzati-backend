package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.Categoria;
import com.pizzati.clientes.entity.MarcaProveedor;
import com.pizzati.clientes.entity.Subcategoria;
import com.pizzati.clientes.services.MarcaProveedorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MarcaProveedorController {
    private final MarcaProveedorService marcaProveedorService;

    public MarcaProveedorController(MarcaProveedorService marcaProveedorService) {
        this.marcaProveedorService = marcaProveedorService;
    }


    @GetMapping(value = "/marcaproveedor/getmarcaproveedor", produces = "application/json")
    MarcaProveedor getMarcaProveedor(@RequestParam("cia") int cia) {
        return marcaProveedorService.findAllByCia(cia);
    }

}
