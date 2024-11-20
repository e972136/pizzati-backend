package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.Producto;
import com.pizzati.clientes.entity.ProductoApp;
import com.pizzati.clientes.entity.dao.ConsultaProducto;
import com.pizzati.clientes.entity.dao.ProductoResponse;
import com.pizzati.clientes.entity.vistas.VistaProductos;
import com.pizzati.clientes.entity.vistas.VistaProductosDisponibles;
import com.pizzati.clientes.services.ProductoService;
import com.pizzati.clientes.services.VistaProductosService;
import com.pizzati.clientes.utilities.LoggerColor;
import com.pizzati.clientes.utilities.ObjetoProductoResponse;
import net.sf.jasperreports.engine.JRException;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.FileSystemResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import static java.util.Objects.isNull;

@RestController
@RequestMapping("/producto")
public class ProductoController {

    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));

    private final ProductoService productoService;
    private final VistaProductosService vistaProductosService;

    public ProductoController(ProductoService productoService, VistaProductosService vistaProductosService) {
        this.productoService = productoService;

        this.vistaProductosService = vistaProductosService;
    }

    @GetMapping(value = "/productos/cia/{cia}", produces = "application/json")
    List<Producto> allProductos(
            @PathVariable int cia
    ) {
        return productoService.productosByCia(cia);
    }

    @GetMapping("/obtenerproductos")
    List<Producto> obtenerproductosporcia(
            @RequestParam int cia
    ) {
        return productoService.productosByCia(cia);
    }

    @GetMapping(value = "/{id}", produces = "application/json")
    ResponseEntity<ProductoResponse> obtenerProducto(
            @PathVariable int id
    ) {
        return ResponseEntity.ok(productoService.findById(id));
    }

    @GetMapping(value = "/vista/producto", produces = "application/json")
    List<VistaProductosDisponibles> getVistaProductosDisponiblesResponseEntity(
            @RequestParam("cia") int cia
    ) {
        return productoService.findAllByCia(cia).stream().filter(x -> x.getExistenciatotal() > 0).toList();
    }

    @GetMapping(value = "/vistaproducto/producto", produces = "application/json")
    Page<VistaProductos> getVistaProductos(
            @PageableDefault(size = 15, sort = "id", direction = Sort.Direction.DESC) Pageable page,
            @RequestParam("cia") int cia
    ) {

        return vistaProductosService.findAllByCia(cia, page);
    }

    @GetMapping(value = "/vistaproducto/productobuscar", produces = "application/json")
    Page<VistaProductos> getVistaProductosBuscar(
            @PageableDefault(size = 15, sort = "id", direction = Sort.Direction.DESC) Pageable page,
            @RequestParam("cia") int cia,
            @RequestParam("busqueda") String busqueda
    ) {
        log.infoGreen("entra");
        if (isNull(busqueda) || busqueda.isEmpty()) {
            log.infoGreen("qty" + vistaProductosService.findAllByCiaBusqueda(cia, busqueda, page).getTotalElements());
            return vistaProductosService.findAllByCia(cia, page);
        } else {
            log.infoGreen("qty" + vistaProductosService.findAllByCiaBusqueda(cia, busqueda, page).getTotalElements());
            return vistaProductosService.findAllByCiaBusqueda(cia, busqueda, page);
        }
    }

    @PutMapping("/reservarproducto")
    Integer reservarProducto(@RequestParam("idproducto") int idproducto, @RequestParam("re") BigDecimal re, @RequestParam("cia") int cia) {
        return productoService.reservarProducto(idproducto, re, cia);
    }

    @GetMapping("/impreso/{format}")
    public ResponseEntity<FileSystemResource> catalogoImpreso(
            @PathVariable String format
    ) throws JRException, FileNotFoundException {
        String filename = "clientes." + format;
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

    @GetMapping("/info_modifica_producto")
    public ConsultaProducto consultaProducto(
        @RequestParam("idproducto") int idproducto,
        @RequestParam("cia") int cia,
        @RequestParam("cod_user") int codUser
    ){
        return productoService.consultaProducto(idproducto,cia,codUser);
    }
    @GetMapping("/obtenerimagen")
    public List<byte[]> obtenerimagen(@RequestParam("idproducto") int idproducto) throws IOException {
        System.out.println("hola"+1);
        return productoService.ObtenerImagenEstablecimiento(idproducto);
    }

    @PostMapping(value="/guardarimagen",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String guardarimagen(@RequestParam("idproducto") int idproducto,@RequestParam("multipart") MultipartFile multipart) throws IOException {
        System.out.println("hola");
        return productoService.SubirImagenEstablecimiento(idproducto,multipart);
    }
    @PostMapping(value="/modificarimagen",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String modificarimagen(@RequestParam("idproducto") int idproducto,@RequestParam("name") String name,@RequestParam("multipart") MultipartFile multipart) throws IOException {
        System.out.println("hola");
        return productoService.modificarimagenestablecimiento(idproducto,name,multipart);
    }
    @PostMapping(value="/eliminarimagen")
    public String eliminarimagen(@RequestParam("idproducto") int idproducto,@RequestParam("name") String name) throws IOException {
        System.out.println("hola");
        return productoService.eliminarimagenestablecimiento(idproducto,name);
    }
    @PostMapping(value = "/guardarproducto")
    public ObjetoProductoResponse guardarProducto(@RequestBody ProductoApp producto) throws IOException {
        if (productoService.getProducto(producto.getCodigo(), producto.getCia()) == null) {
            Integer i = productoService.saveProducto(producto).getId();
            if(i!=0)
                log.infoGreen("Producto ingresado satisfactoriamente con id: "+i);
            ObjetoProductoResponse obj = new ObjetoProductoResponse(i, i == 0 ? "No se pudo ingresar el producto, ha ocurrido un error!" : "Producto ingresado satisfactoriamente!");
            return obj;
        } else {
            ObjetoProductoResponse obj = new ObjetoProductoResponse(0, "No se pudo ingresar el producto, este código ya existe!");
            return obj;
        }
    }
    @GetMapping(value="/obtenerunaimagen")
    public byte[] obtenerunaimagen(@RequestParam("filepath") String filepath) throws IOException {
        return productoService.ObtenerImagenEstablecimientouna(filepath);
    }

}
