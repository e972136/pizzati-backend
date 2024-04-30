package com.pizzati.clientes.controller.thymeleaf;

import com.pizzati.clientes.entity.Company;
import com.pizzati.clientes.entity.Producto;
import com.pizzati.clientes.entity.dao.InformacionPedido;
import com.pizzati.clientes.entity.dao.FacturaDetalleResponse;
import com.pizzati.clientes.entity.dao.FacturaListado;
import com.pizzati.clientes.entity.dao.ProductoDetalleRequest;
import com.pizzati.clientes.services.CompanyService;
import com.pizzati.clientes.services.FacturaService;
import com.pizzati.clientes.services.ProductoService;
import com.pizzati.clientes.services.VendedorService;
import com.pizzati.clientes.utilities.LoggerColor;
import com.pizzati.clientes.utilities.TipoMensaje;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

import static com.pizzati.clientes.utilities.MetodosGenerales.cambioFormatoAEstandar;

@CrossOrigin
@Controller
@RequestMapping("/factura")
public class FacturasThymeleafController {
    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));
    private final FacturaService facturaService;
    private final CompanyService companyService;
    private final ProductoService productoService;

    private final VendedorService vendedorService;

    public FacturasThymeleafController(FacturaService facturaService, CompanyService companyService, ProductoService productoService, VendedorService vendedorService) {
        this.facturaService = facturaService;
        this.companyService = companyService;
        this.productoService = productoService;
        this.vendedorService = vendedorService;
    }

    @GetMapping()
    public String menuFacturas(){
        return "factura/facturas-principal";
    }


    @GetMapping("/cia/{cia}")
    public ModelAndView getAllFacturasPorCia(
            @PathVariable int cia,
            HttpServletRequest request
    ){
        Company company = companyService.findById(cia);

        ModelAndView mav = new ModelAndView("factura/facturas-list");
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
            @RequestParam(required = false) String obs,
            HttpServletRequest request
    ){
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if(cia == null){
            return new ModelAndView("facturas-principal");
        }

        ModelAndView mav = new ModelAndView("facturas-crear");
        mav.addObject("vendedores",vendedorService.findAllByCia(cia));
        mav.addObject("detalleFinal", InformacionPedido.of(null,"PROFORMA",-1,null,"",""));

        if(codigo!=null){
            mav.addObject("producto",ProductoDetalleRequest.of(codigo,cantidad,precio,obs));
        }else{
            mav.addObject("producto",new ProductoDetalleRequest());
        }

        BigDecimal total = obtenerCarrito(request).stream().map(e -> new BigDecimal(e.getTotal())).reduce(BigDecimal.ZERO, (st, ele) -> st.add(ele));
        BigDecimal subTotal = total.divide(BigDecimal.valueOf(1.15), RoundingMode.HALF_DOWN).setScale(2);
        BigDecimal isv = total.subtract(subTotal).setScale(2);
        mav.addObject("totalFactura", cambioFormatoAEstandar(total.setScale(2).toString()));
        mav.addObject("subTotal",cambioFormatoAEstandar(subTotal.toString()));
        mav.addObject("isv",cambioFormatoAEstandar(isv.toString()));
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


    private void mensajeErrorDetalle(ModelAndView mav,RedirectAttributes redirectAttrs, String mensaje,String tipoMensaje, ProductoDetalleRequest producto){
        redirectAttrs
                .addFlashAttribute("mensaje", mensaje)
                .addFlashAttribute("clase", tipoMensaje);
        mav.addObject("codigo",producto.getCodigo());
        mav.addObject("cantidad",producto.getCantidad());
        mav.addObject("precio",producto.getPrecioVendido());
        mav.addObject("obs",producto.getObs());
    }


    @PostMapping("/detalle")
    public ModelAndView agregarCarrito(
            @ModelAttribute ProductoDetalleRequest productoNuevo,
            HttpServletRequest request,
            RedirectAttributes redirectAttrs
    ){



        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if(cia == null){
            return new ModelAndView("facturas-principal");
        }


        ModelAndView mav = new ModelAndView("redirect:/factura/crearFactura");

        if(productoNuevo.getCantidad() <= 0){
            mensajeErrorDetalle(mav,redirectAttrs,"Debe ingresar una cantidad valida", TipoMensaje.WARNING.getData(),productoNuevo);
            return mav;
        }



        if(productoNuevo.getPrecioVendido()<=0){
            mensajeErrorDetalle(mav,redirectAttrs,"Debe ingresar un precio valido!",TipoMensaje.WARNING.getData(),productoNuevo);
            return mav;
        }

        double v = productoNuevo.getCantidad() * productoNuevo.getPrecioVendido();


        ArrayList<FacturaDetalleResponse> carrito = obtenerCarrito(request);



        Producto productoBD =  productoService.getProducto(productoNuevo.getCodigo(),cia);

        //validar si ya esta en el carrito
        for(FacturaDetalleResponse act:carrito){
            if(act.getIdProducto() == productoBD.getId()){
                mensajeErrorDetalle(mav,redirectAttrs,"Producto ya existe en listado!",TipoMensaje.WARNING.getData(),productoNuevo);
                return mav;
            }
        }


        if(productoBD != null){

            if(productoNuevo.getCantidad()>productoBD.getExistencia()){
                mensajeErrorDetalle(mav,redirectAttrs,"No se tiene suficiente existencia!",TipoMensaje.WARNING.getData(),productoNuevo);
                return mav;
            }

            if(productoNuevo.getPrecioVendido()<productoBD.getPreciocompra().doubleValue()){
                mensajeErrorDetalle(mav,redirectAttrs,"Problema con el precio de venta!",TipoMensaje.WARNING.getData(),productoNuevo);
                return mav;
            }

            log.infoGreen(productoNuevo.toString());

            FacturaDetalleResponse detalle = FacturaDetalleResponse.builder()
                    .idProducto(productoBD.getId())
                    .productoDescripcion(productoBD.getDescripcion())
                    .codigo(productoBD.getCodigo())
                    .cantidad(productoNuevo.getCantidad())
                    .precioUnitario(productoBD.getPreciocompra()+"")
                    .precioVendido(productoNuevo.getPrecioVendido()+"")
                    .costo(productoBD.getPreciocompra()+"")
                    .observacion(productoNuevo.getObs())
                    .total(v+"")
                    .build();
            carrito.add(detalle);
            guardarCarrito(carrito,request);
        }else{
            mensajeErrorDetalle(mav,redirectAttrs,"Codigo no existe!",TipoMensaje.WARNING.getData(),productoNuevo);
        }
        return mav;
    }


    @PostMapping("/detalle-final")
    public ModelAndView agregarCarrito(
            @ModelAttribute InformacionPedido detalleFinal,
            HttpServletRequest request,
            RedirectAttributes redirectAttrs
    ) {
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if(cia == null){
            return new ModelAndView("facturas-principal");
        }


        ModelAndView mav = new ModelAndView("redirect:/factura/crearFactura");

        if(detalleFinal.getIdVendedor()==-1){
            redirectAttrs
                    .addFlashAttribute("mensaje", "Debe elegir un vendedor!")
                    .addFlashAttribute("clase", TipoMensaje.WARNING.getData());
            return mav;
        }


        ArrayList<FacturaDetalleResponse> carrito = obtenerCarrito(request);

        if(carrito.isEmpty()){
            redirectAttrs
                    .addFlashAttribute("mensaje", "No hay productos elegidos!")
                    .addFlashAttribute("clase", TipoMensaje.WARNING.getData());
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

    @GetMapping("/verFactura")
    public ModelAndView verFactura(
            @RequestParam long id
    ){
        ModelAndView mav = new ModelAndView("factura/facturas-ver");
        FacturaListado factura = FacturaListado.fromEntity(facturaService.findFacturaId(id));
        List<FacturaDetalleResponse> facturaDetalle = facturaService.findDetalleFactura(id);
        mav.addObject("cia",factura.cia());
        mav.addObject("factura",factura);
        mav.addObject("facturaDetalle",facturaDetalle);
        return mav;
    }
}
