package com.pizzati.clientes.controller.thymeleaf;

import com.pizzati.clientes.entity.Company;
import com.pizzati.clientes.entity.Producto;
import com.pizzati.clientes.entity.dao.FacturaDetalleFinal;
import com.pizzati.clientes.entity.dao.FacturaDetalleResponse;
import com.pizzati.clientes.entity.dao.FacturaListado;
import com.pizzati.clientes.entity.dao.ProductoDetalleRequest;
import com.pizzati.clientes.services.CompanyService;
import com.pizzati.clientes.services.FacturaService;
import com.pizzati.clientes.services.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@CrossOrigin
@Controller
@RequestMapping("/factura")
public class FacturasThymeleafController {
    private final FacturaService facturaService;
    private final CompanyService companyService;
    private final ProductoService productoService;

    public FacturasThymeleafController(FacturaService facturaService, CompanyService companyService, ProductoService productoService) {
        this.facturaService = facturaService;
        this.companyService = companyService;
        this.productoService = productoService;
    }

    @GetMapping()
    public String menuFacturas(){
        return "facturas-principal";
    }


    @GetMapping("/cia/{cia}")
    public ModelAndView getAllFacturasPorCia(
            @PathVariable int cia,
            HttpServletRequest request
    ){
        Company company = companyService.findById(cia);

        ModelAndView mav = new ModelAndView("facturas-list");
        request.getSession().setAttribute("cia",cia);
        request.getSession().setAttribute("ciaNombre",company.getCompany());
        List<FacturaListado> list = facturaService.findAllForSales(cia).stream().map(FacturaListado::fromEntity).toList();
        mav.addObject("facturas",list);
        return mav;
    }

    @GetMapping("/crearFactura")
    public ModelAndView addFactura(
            @RequestParam(required = false) String codigo,
            @RequestParam(required = false) Integer cantidad,
            @RequestParam(required = false) Double precio,
            HttpServletRequest request
    ){
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if(cia == null){
            return new ModelAndView("facturas-principal");
        }

        ModelAndView mav = new ModelAndView("facturas-crear");
        mav.addObject("cia",cia);

        mav.addObject("detalleFinal",FacturaDetalleFinal.of(null,"PROFORMA"));

        if(codigo!=null){
            mav.addObject("producto",ProductoDetalleRequest.of(codigo,cantidad,precio));
        }else{
            mav.addObject("producto",new ProductoDetalleRequest());
        }

        BigDecimal total = obtenerCarrito(request).stream().map(e -> new BigDecimal(e.getTotal())).reduce(BigDecimal.ZERO, (st, ele) -> st.add(ele));
        mav.addObject("totalFactura",total);
        return mav;
    }

    @GetMapping("detalle_borrar")
    public ModelAndView eliminarCarrito(
            @RequestParam int id,
            HttpServletRequest request
    ){
        ArrayList<FacturaDetalleResponse> carrito = obtenerCarrito(request);
        if(!carrito.isEmpty() && carrito.get(id)!=null){
            carrito.remove(id);
            guardarCarrito(carrito,request);
        }
        ModelAndView mav = new ModelAndView("redirect:/factura/crearFactura");
        return mav;
    }


    @PostMapping("/detalle")
    public ModelAndView agregarCarrito(
            @ModelAttribute ProductoDetalleRequest producto,
            HttpServletRequest request,
            RedirectAttributes redirectAttrs
    ){



        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if(cia == null){
            return new ModelAndView("facturas-principal");
        }


        ModelAndView mav = new ModelAndView("redirect:/factura/crearFactura");

        if(producto.getCantidad() <= 0){
            redirectAttrs
                    .addFlashAttribute("mensaje", "Debe ingresar una cantidad valida")
                    .addFlashAttribute("clase", "warning");
            mav.addObject("codigo",producto.getCodigo());
            mav.addObject("cantidad",producto.getCantidad());
            mav.addObject("precio",producto.getPrecioVendido());
            return mav;
        }



        if(producto.getPrecioVendido()<=0){
            redirectAttrs
                    .addFlashAttribute("mensaje", "Debe ingresar un precio valido")
                    .addFlashAttribute("clase", "warning");
            mav.addObject("codigo",producto.getCodigo());
            mav.addObject("cantidad",producto.getCantidad());
            mav.addObject("precio",producto.getPrecioVendido());
            return mav;
        }

        double v = producto.getCantidad() * producto.getPrecioVendido();


        ArrayList<FacturaDetalleResponse> carrito = obtenerCarrito(request);
        Producto productoBD =  productoService.getProducto(producto.getCodigo(),cia);
        if(productoBD != null){

            if(producto.getCantidad()>productoBD.getExistencia()){
                redirectAttrs
                        .addFlashAttribute("mensaje", "No se tiene suficiente existencia ("+productoBD.getExistencia()+")")
                        .addFlashAttribute("clase", "warning");
                mav.addObject("codigo",producto.getCodigo());
                mav.addObject("cantidad",producto.getCantidad());
                mav.addObject("precio",producto.getPrecioVendido());
                return mav;
            }

            if(producto.getPrecioVendido()<productoBD.getPreciocompra().doubleValue()){

                redirectAttrs
                        .addFlashAttribute("mensaje", "Problema con el precio de venta")
                        .addFlashAttribute("clase", "warning");
                mav.addObject("codigo",producto.getCodigo());
                mav.addObject("cantidad",producto.getCantidad());
                mav.addObject("precio",producto.getPrecioVendido());
                return mav;
            }

            FacturaDetalleResponse detalle = FacturaDetalleResponse.builder()
                    .idProducto(productoBD.getId())
                    .codigo(productoBD.getCodigo())
                    .productoDescripcion(productoBD.getDescripcion())
                    .cantidad(producto.getCantidad())
                    .precioUnitario(productoBD.getPreciocompra()+"")
                    .precioVendido(producto.getPrecioVendido()+"")
                    .total(v+"")
                    .build();
            carrito.add(detalle);
            guardarCarrito(carrito,request);
        }else{
            redirectAttrs
                    .addFlashAttribute("mensaje", "Codigo no existe!")
                    .addFlashAttribute("clase", "warning");
            mav.addObject("codigo",producto.getCodigo());
            mav.addObject("cantidad",producto.getCantidad());
            mav.addObject("precio",producto.getPrecioVendido());
        }
        return mav;
    }


    @PostMapping("/detalle-final")
    public ModelAndView agregarCarrito(
            @ModelAttribute FacturaDetalleFinal detalleFinal,
            HttpServletRequest request,
            RedirectAttributes redirectAttrs
    ) {
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if(cia == null){
            return new ModelAndView("facturas-principal");
        }


        ModelAndView mav = new ModelAndView("redirect:/factura/crearFactura");
        ArrayList<FacturaDetalleResponse> carrito = obtenerCarrito(request);

        if(carrito.isEmpty()){
            redirectAttrs
                    .addFlashAttribute("mensaje", "No hay productos elegidos!")
                    .addFlashAttribute("clase", "warning");
            return mav;
        }

        ArrayList<String> guardado = facturaService.guardarFactura(carrito,detalleFinal,cia);

        if(guardado.isEmpty()){
            redirectAttrs
                    .addFlashAttribute("mensaje", "Exito!")
                    .addFlashAttribute("clase", "success");
            guardarCarrito(new ArrayList<>(),request);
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
