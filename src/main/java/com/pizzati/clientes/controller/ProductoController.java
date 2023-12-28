package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.Producto;
import com.pizzati.clientes.entity.dao.ProductoResponse;
import com.pizzati.clientes.entity.dao.vistas.VistaProductosDisponibles;
import com.pizzati.clientes.services.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/producto")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping(value="/productos/cia/{cia}",produces = "application/json")
    List<Producto> allProductos(
            @PathVariable int cia
    ){
        return productoService.productosByCia(cia);
    }
    @GetMapping("/obtenerproductos")
    List<Producto> obtenerproductosporcia(
            @RequestParam int cia
    ){
        return productoService.productosByCia(cia);
    }

    @GetMapping(value = "/{id}",produces = "application/json")
    ResponseEntity<ProductoResponse> obtenerProducto(
            @PathVariable int id
    ){
        return ResponseEntity.ok(productoService.findById(id));
    }

    @GetMapping(value = "/vista/producto", produces = "application/json")
    List<VistaProductosDisponibles> getVistaProductosDisponiblesResponseEntity(
            @RequestParam("cia") int cia
    ){
        return productoService.findAllByCia(cia);
    }
    @PutMapping("/reservarproducto")
    Integer reservarProducto(@RequestParam("idproducto") int idproducto, @RequestParam("re") BigDecimal re, @RequestParam("cia") int cia){
        return productoService.reservarProducto(idproducto,re,cia);
    }
}
