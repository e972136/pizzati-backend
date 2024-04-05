package com.pizzati.clientes.controller.thymeleaf;

import com.pizzati.clientes.entity.vistas.VistaProductosDisponibles;
import com.pizzati.clientes.services.ProductoService;
import com.pizzati.clientes.services.VendedorService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.SortDefault;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.data.domain.Page;

import javax.servlet.http.HttpServletRequest;

import static java.util.Objects.isNull;

@Controller
@RequestMapping("/producto")
public class ProductosThymeleafController {
    private final ProductoService productoService;
    private final VendedorService vendedorService;

    public ProductosThymeleafController(ProductoService productoService, VendedorService vendedorService) {
        this.productoService = productoService;
        this.vendedorService = vendedorService;
    }

    @GetMapping("/cia")
    public ModelAndView getAllProductos(
//            @PageableDefault(size = 15,sort = "existencia_total",direction  = Sort.Direction.DESC) Pageable page,
            @PageableDefault(size = 15)
            @SortDefault.SortDefaults({
                    @SortDefault(sort = "existe", direction = Sort.Direction.DESC),
                    @SortDefault(sort = "descripcion", direction = Sort.Direction.ASC)
            }) Pageable page,
            @RequestParam(required = false) String busqueda,
            HttpServletRequest request
    ){
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (isNull(cia)) {
            return new ModelAndView("redirect:/pedido");
        }

        ModelAndView mav = new ModelAndView("./producto/productos-listado");
        Page<VistaProductosDisponibles> productos;
        if(isNull(busqueda) || busqueda.isEmpty()){
            productos = productoService.findAllByCia(cia,page);
        }else {
            productos = productoService.findAllByCiaBusqueda(cia,busqueda,page);
        }

        mav.addObject("productos", productos);
        return mav;
    }

    @GetMapping("/id")
    public ModelAndView addProducto(
            @RequestParam String codigo,
            HttpServletRequest request
    ){
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (cia == null) {
            return new ModelAndView("redirect:/pedido");
        }
        ModelAndView mav = new ModelAndView("redirect:/pedido/crearPedido");
        mav.addObject("codigoProducto",codigo);
        return mav;
    }
}
