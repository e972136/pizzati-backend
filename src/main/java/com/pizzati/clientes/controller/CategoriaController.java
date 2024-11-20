package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.Categoria;
import com.pizzati.clientes.entity.Subcategoria;
import com.pizzati.clientes.services.CategoriaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public class CategoriaController {
    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }
    @GetMapping(value = "/categoria/getcategoria", produces = "application/json")
    List<Categoria> getCategoria(@RequestParam("cia") int cia) {
        return categoriaService.findAllByCia(cia);
    }
    @GetMapping(value="/categoria/getsubcategoria",produces = "application/json")
    List<Subcategoria> getSubcategoria(@RequestParam("idcategoria") int idcategoria){
        return categoriaService.findAllByIdCategoria(idcategoria);
    }
}
