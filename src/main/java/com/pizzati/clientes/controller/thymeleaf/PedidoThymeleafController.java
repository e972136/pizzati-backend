package com.pizzati.clientes.controller.thymeleaf;

import com.pizzati.clientes.entity.Company;
import com.pizzati.clientes.entity.Producto;
import com.pizzati.clientes.entity.Vendedor;
import com.pizzati.clientes.entity.dao.*;
import com.pizzati.clientes.services.CompanyService;
import com.pizzati.clientes.services.PedidoService;
import com.pizzati.clientes.services.ProductoService;
import com.pizzati.clientes.services.VendedorService;
import com.pizzati.clientes.utilities.EstadosPedido;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.pizzati.clientes.utilities.MetodosGenerales.cambioFormatoAEstandar;
import static java.util.Objects.isNull;

@CrossOrigin
@Controller
@RequestMapping("/pedido")
public class PedidoThymeleafController {
    private final PedidoService pedidoService;
    private final CompanyService companyService;
    private final ProductoService productoService;
    private final VendedorService vendedorService;


    public PedidoThymeleafController(PedidoService pedidoService, CompanyService companyService, ProductoService productoService, VendedorService vendedorService) {
        this.pedidoService = pedidoService;
        this.companyService = companyService;
        this.productoService = productoService;
        this.vendedorService = vendedorService;
    }

    @GetMapping()
    public String menuPedidos() {
        return "/pedido/pedidos-principal";
    }

    @GetMapping("/cia")
    public ModelAndView getAllPedidos(
            @RequestParam int cia,
            HttpServletRequest request
    ) {
        ModelAndView mav = new ModelAndView("/pedido/pedidos-list");
        Company company = companyService.findById(cia);
        request.getSession().setAttribute("cia", cia);
        request.getSession().setAttribute("ciaNombre", company.getCompany());

        Map<Integer, String> collectVendedores = vendedorService.findAllByCia(cia).stream().collect(Collectors.toMap(Vendedor::getId, Vendedor::getNombreVendedor));

        List<PedidoVistaTh> list = pedidoService.findAllEstado(EstadosPedido.INGRESADO, cia).stream().map(p -> {
            int id = p.getId();
            String vendedor = collectVendedores.getOrDefault(p.getIdvendedor(), "Tienda");
            String total = cambioFormatoAEstandar(p.getTotal().toString());
            String fechaOrden = p.getFechaorden().toString().substring(0, 10);
            return new PedidoVistaTh(id, vendedor, total, fechaOrden);
        }).toList();

        mav.addObject("pedidos", list);
        return mav;
    }

    @GetMapping("crearPedido")
    public ModelAndView crearPedido(
            @RequestParam(required = false) String codigoProducto,
            @ModelAttribute ProductoSolicitudTh detalle,
            HttpServletRequest request
    ) {

        System.out.println(codigoProducto);
        System.out.println(detalle);


        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (cia == null) {
            return new ModelAndView("/pedido/pedidos-principal");
        }

        ModelAndView mav = new ModelAndView("/pedido/pedidos-crear");

        mav.addObject("vendedores", vendedorService.findAllByCia(cia));
        mav.addObject("detalleFinal", InformacionPedido.of(null,"PROFORMA",-1,1));

        detalle = new ProductoSolicitudTh(null,null,null,null,null,null,null,null,null,null,null,null);

        if (codigoProducto != null && !codigoProducto.isEmpty()) {
            Producto bd = productoService.getProducto(codigoProducto, cia);
            if(bd!=null){
                detalle =  new ProductoSolicitudTh(
                        bd.getId(),
                        bd.getCodigo(),
                        bd.getDescripcion(),
                        detalle.cantidad(),
                        bd.getPrecio1().toString(),bd.getPrecio2().toString(),bd.getPrecio3().toString(),bd.getPrecio4().toString(),bd.getPrecio5().toString(),
                        detalle.precioVendido(),
                        bd.getPreciocompra(),
                        detalle.obs());
            }
        }

        mav.addObject("detalle",detalle);

        BigDecimal total = obtenerCarrito(request).stream().map(ProductoSolicitudTh::total).reduce(BigDecimal.ZERO, (st, ele) -> st.add(ele));
        BigDecimal subTotal = total.divide(BigDecimal.valueOf(1.15), RoundingMode.HALF_DOWN).setScale(2);
        BigDecimal isv = total.subtract(subTotal).setScale(2);
        mav.addObject("totalFactura", cambioFormatoAEstandar(total.setScale(2).toString()));
        mav.addObject("subTotal", cambioFormatoAEstandar(subTotal.toString()));
        mav.addObject("isv", cambioFormatoAEstandar(isv.toString()));
        return mav;
    }


    @PostMapping("/detalle")
    public ModelAndView agregarCarrito(
            @ModelAttribute ProductoSolicitudTh productoNuevo,
            HttpServletRequest request,
            RedirectAttributes redirectAttrs
    ) {
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (cia == null) {
            return new ModelAndView("/pedido/pedidos-principal");
        }
        ModelAndView mav = new ModelAndView("redirect:/pedido/crearPedido");

        if (productoNuevo.cantidad() <= 0) {
            mensajeErrorDetalle(mav, redirectAttrs, "Debe ingresar una cantidad valida", "warning", productoNuevo);
            return mav;
        }

        if (productoNuevo.precioVendido().doubleValue() <= 0.0) {
            mensajeErrorDetalle(mav, redirectAttrs, "Debe ingresar un precio valido!", "warning", productoNuevo);
            return mav;
        }

        ArrayList<ProductoSolicitudTh> carrito = obtenerCarrito(request);

        for (ProductoSolicitudTh act : carrito) {
            if (act.idProducto() == productoNuevo.idProducto()) {
                mensajeErrorDetalle(mav, redirectAttrs, "Producto ya existe en listado!", "warning", productoNuevo);
                return mav;
            }
        }

        Producto productoBD = productoService.getProducto(productoNuevo.codigoProducto(), cia);

        if (isNull(productoBD)) {
            mensajeErrorDetalle(mav, redirectAttrs, "Codigo no existe!", "warning", productoNuevo);
            return mav;
        }

        if (productoNuevo.cantidad() > productoBD.getExistencia()) {
            mensajeErrorDetalle(mav, redirectAttrs, "No se tiene suficiente existencia!", "warning", productoNuevo);
            return mav;
        }

        if (productoNuevo.precioVendido().compareTo(productoBD.getPreciocompra()) < 0) {
            mensajeErrorDetalle(mav, redirectAttrs, "Problema con el precio de venta!", "warning", productoNuevo);
            return mav;
        }

        carrito.add(new ProductoSolicitudTh(
                productoBD.getId(),
                productoNuevo.codigoProducto(),
                productoBD.getDescripcion(),
                productoNuevo.cantidad(),
                productoNuevo.precio1(),
                productoNuevo.precio2(),
                productoNuevo.precio3(),
                productoNuevo.precio4(),
                productoNuevo.precio5(),
                productoNuevo.precioVendido(),
                productoBD.getPreciocompra(),
                productoNuevo.obs())
        );
        guardarCarrito(carrito, request);
        return mav;
    }


    @GetMapping("detalle_borrar")
    public ModelAndView eliminarDeCarrito(
            @RequestParam int id,
            HttpServletRequest request
    ) {
        ArrayList<ProductoSolicitudTh> carrito = obtenerCarrito(request);
        if (!carrito.isEmpty() && carrito.get(id) != null) {
            carrito.remove(id);
            guardarCarrito(carrito, request);
        }
        ModelAndView mav = new ModelAndView("redirect:/pedido/crearPedido");
        return mav;
    }


    @PostMapping("/detalle-final")
    public ModelAndView guardarCarrito(
            @ModelAttribute InformacionPedido detalleFinal,
            HttpServletRequest request,
            RedirectAttributes redirectAttrs
    ){
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if(cia == null){
            return new ModelAndView("facturas-principal");
        }

        ModelAndView mav = new ModelAndView("redirect:/pedido/crearPedido");

        if(detalleFinal.getIdVendedor()==-1){
            redirectAttrs
                    .addFlashAttribute("mensaje", "Debe elegir un vendedor!")
                    .addFlashAttribute("clase", "warning");
            return mav;
        }

        ArrayList<ProductoSolicitudTh> carrito = obtenerCarrito(request);

        if(carrito.isEmpty()){
            redirectAttrs
                    .addFlashAttribute("mensaje", "No hay productos elegidos!")
                    .addFlashAttribute("clase", "warning");
            return mav;
        }



        ArrayList<String> guardado = pedidoService.guardarPedido(carrito,detalleFinal,cia);

        if(guardado.isEmpty()){
            redirectAttrs
                    .addFlashAttribute("mensaje", "Exito!")
                    .addFlashAttribute("clase", "success");
            guardarCarrito(new ArrayList<>(),request);
        }


        return mav;
    }

    private ArrayList<ProductoSolicitudTh> obtenerCarrito(HttpServletRequest request) {
        ArrayList<ProductoSolicitudTh> carrito = (ArrayList<ProductoSolicitudTh>) request.getSession().getAttribute("carrito");
        if (carrito == null) {
            carrito = new ArrayList<>();
        }
        return carrito;
    }

    private void guardarCarrito(ArrayList<ProductoSolicitudTh> carrito, HttpServletRequest request) {
        request.getSession().setAttribute("carrito", carrito);
    }

    private void mensajeErrorDetalle(ModelAndView mav, RedirectAttributes redirectAttrs, String mensaje, String tipoMensaje, ProductoSolicitudTh producto) {
        redirectAttrs
                .addFlashAttribute("mensaje", mensaje)
                .addFlashAttribute("clase", tipoMensaje);

        mav.addObject("codigoProducto", producto.codigoProducto());
        mav.addObject("cantidad", producto.cantidad());
        mav.addObject("precio", producto.precioVendido());
        mav.addObject("obs", producto.obs());
    }

}
