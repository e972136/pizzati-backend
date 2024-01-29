package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.Producto;
import com.pizzati.clientes.entity.dao.AjusteEntradaInventarioDAO;
import com.pizzati.clientes.entity.dao.ProductoResponse;
import com.pizzati.clientes.entity.vistas.VistaProductosDisponibles;
import com.pizzati.clientes.services.ProductoService;
import net.sf.jasperreports.engine.JRException;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.FileNotFoundException;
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

    @GetMapping("/impreso/{format}")
    public ResponseEntity<FileSystemResource> catalogoImpreso(
            @PathVariable String format
    )throws JRException, FileNotFoundException {
        String filename = "clientes."+format;
        String filePath = "C:\\patito\\" + filename;
        productoService.generarReporte(format);
        File file = new File(filePath);
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename);
        headers.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_PDF_VALUE);

        return ResponseEntity.ok()
                .headers(headers)
                .contentLength(file.length())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(new FileSystemResource(file));
    }

    @GetMapping("/ajuste-inventario")
    public ResponseEntity<List<AjusteEntradaInventarioDAO>> consultaAjusteEntradaInventario(){
        return ResponseEntity.ok(productoService.findAllajusteEntradaInventario());
    }

}
