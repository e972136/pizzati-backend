package com.pizzati.clientes.controller.thymeleaf;

import com.pizzati.clientes.entity.Factura;
import com.pizzati.clientes.entity.FacturaDetalle;
import com.pizzati.clientes.entity.Producto;
import com.pizzati.clientes.entity.dao.FacturaDetalleResponse;
import com.pizzati.clientes.entity.dao.FacturaListado;
import com.pizzati.clientes.services.FacturaService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@CrossOrigin
@Controller
@RequestMapping("/factura")
public class FacturasThymeleafController {
    private final FacturaService facturaService;

    public FacturasThymeleafController(FacturaService facturaService) {
        this.facturaService = facturaService;
    }

    @GetMapping()
    public String menuFacturas(){
        return "facturas-principal";
    }


    @GetMapping("/cia/{cia}")
    public ModelAndView getAllFacturasPorCia(
            @PathVariable int cia
    ){
        ModelAndView mav = new ModelAndView("facturas-list");
        List<FacturaListado> list = facturaService.findAllForSales(cia).stream().map(FacturaListado::fromEntity).toList();
        mav.addObject("cia",cia);
        mav.addObject("facturas",list);
        return mav;
    }

    @GetMapping("/crearFactura/{cia}")
    public ModelAndView addFactura(
            @PathVariable int cia,
            HttpServletRequest request
    ){
        ModelAndView mav = new ModelAndView("facturas-crear");

        mav.addObject("cia",cia);
        mav.addObject("producto",new FacturaDetalleResponse());
        BigDecimal total = obtenerCarrito(request).stream().map(e -> new BigDecimal(e.getTotal())).reduce(BigDecimal.ZERO, (st, ele) -> st.add(ele));
        mav.addObject("total",total);
        return mav;
    }

    @PostMapping("/detalle")
    public ModelAndView agregarCarrigo(
            @ModelAttribute FacturaDetalleResponse producto,
            HttpServletRequest request
    ){
        ModelAndView mav = new ModelAndView("redirect:/factura/crearFactura/1");

        if(producto.getCantidad() == 0){
            return mav;
        }

        if(producto.getPrecioVendido().isEmpty()){
            return mav;
        }

        double v = producto.getCantidad() * Double.parseDouble(producto.getPrecioVendido());


        ArrayList<FacturaDetalleResponse> carrito = obtenerCarrito(request);
        Producto productoBD =  facturaService.getProducto(producto.getCodigo());
        if(productoBD != null){
            FacturaDetalleResponse detalle = FacturaDetalleResponse.builder()
                    .idProducto(productoBD.getId())
                    .codigo(productoBD.getCodigo())
                    .productoDescripcion(productoBD.getDescripcion())
                    .cantidad(producto.getCantidad())
                    .precioVendido(producto.getPrecioVendido())
                    .total(v+"")
                    .build();
            carrito.add(detalle);
            guardarCarrito(carrito,request);
        }
        return mav;
    }


    private ArrayList<FacturaDetalleResponse> obtenerCarrito(HttpServletRequest request){
        ArrayList<FacturaDetalleResponse> carrito = (ArrayList<FacturaDetalleResponse>) request.getSession().getAttribute("carrito");
        if(carrito == null){
            carrito = new ArrayList<>();
        }
        return  carrito;
    }

    private  void guardarCarrito(ArrayList<FacturaDetalleResponse> carrito,HttpServletRequest request ){
        request.getSession().setAttribute("carrito",carrito);
    }

    //    verFactura(id=${factura.id}
    @GetMapping("/verFactura")
    public ModelAndView verFactura(
            @RequestParam long id
    ){
        ModelAndView mav = new ModelAndView("facturas-ver");
        FacturaListado factura = FacturaListado.fromEntity(facturaService.findFacturaId(id));
        List<FacturaDetalleResponse> facturaDetalle = facturaService.findDetalleFactura(id);
        mav.addObject("cia",factura.getCia());
        mav.addObject("factura",factura);
        mav.addObject("facturaDetalle",facturaDetalle);
        return mav;
    }
}
