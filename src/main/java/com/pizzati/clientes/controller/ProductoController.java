package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.Producto;
import com.pizzati.clientes.entity.dao.ProductoResponse;
import com.pizzati.clientes.entity.vistas.VistaProductos;
import com.pizzati.clientes.entity.vistas.VistaProductosDisponibles;
import com.pizzati.clientes.services.ProductoService;
import com.pizzati.clientes.services.VistaProductosService;
import net.sf.jasperreports.engine.JRException;
import org.springframework.core.io.FileSystemResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigDecimal;
import java.util.List;

import static java.util.Objects.isNull;

@RestController
@RequestMapping("/producto")
public class ProductoController {

    private final ProductoService productoService;
    private final VistaProductosService vistaProductosService;

    public ProductoController(ProductoService productoService, VistaProductosService vistaProductosService) {
        this.productoService = productoService;

        this.vistaProductosService = vistaProductosService;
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
        return productoService.findAllByCia(cia).stream().filter(x->x.getExistenciatotal()>0).toList();
    }

    @GetMapping(value = "/vistaproducto/producto", produces = "application/json")
    Page<VistaProductos> getVistaProductos(
            @PageableDefault(size = 15,sort = "id",direction  = Sort.Direction.DESC) Pageable page,
            @RequestParam("cia") int cia
    ){

        return vistaProductosService.findAllByCia(cia, page);
    }
    @GetMapping(value = "/vistaproducto/productobuscar", produces = "application/json")
    Page<VistaProductos> getVistaProductosBuscar(
            @PageableDefault(size = 15,sort = "id",direction  = Sort.Direction.DESC) Pageable page,
            @RequestParam("cia") int cia,
            @RequestParam("busqueda") String busqueda
    ){
        System.out.println("entra");
        if(isNull(busqueda) || busqueda.isEmpty()){
            System.err.println("qty"+vistaProductosService.findAllByCiaBusqueda(cia,busqueda,page).getTotalElements());

            return vistaProductosService.findAllByCia(cia,page);
        }else{
            System.err.println("qty"+vistaProductosService.findAllByCiaBusqueda(cia,busqueda,page).getTotalElements());

        return vistaProductosService.findAllByCiaBusqueda(cia,busqueda,page);
        }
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



}
