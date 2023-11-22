package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.Producto;
import com.pizzati.clientes.entity.dao.ProductoResponse;
import com.pizzati.clientes.services.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/producto")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping(value="/productos/cia/{cia}",produces = "application/json")
    ResponseEntity<List<Producto>> allProductos(
            @PathVariable int cia
    ){
        return ResponseEntity.ok(productoService.productosByCia(cia));
    }

    @GetMapping(value = "/{id}",produces = "application/json")
    ResponseEntity<ProductoResponse> obtenerProducto(
            @PathVariable int id
    ){
        return ResponseEntity.ok(productoService.findById(id));
    }

}
