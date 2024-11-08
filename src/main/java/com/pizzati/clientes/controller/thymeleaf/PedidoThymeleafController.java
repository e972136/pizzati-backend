package com.pizzati.clientes.controller.thymeleaf;

import com.pizzati.clientes.entity.*;
import com.pizzati.clientes.entity.dao.*;
import com.pizzati.clientes.entity.vistas.VistaPedidosEnSala;
import com.pizzati.clientes.services.*;
import com.pizzati.clientes.utilities.*;
import net.sf.jasperreports.engine.JRException;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.MessageFormat;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static com.pizzati.clientes.utilities.MetodosGenerales.cambioFormatoAEstandar;
import static com.pizzati.clientes.utilities.MetodosGenerales.valoresFactura;
import static com.pizzati.clientes.utilities.MetodosGeneralesWeb.buscarConsumidorFinal;
import static com.pizzati.clientes.utilities.MetodosGeneralesWeb.mensajeErrorDetalle;
import static java.util.Objects.isNull;

import java.io.File;
import org.springframework.http.HttpHeaders;

@CrossOrigin
@Controller
@RequestMapping("/pedido")
public class PedidoThymeleafController
        implements ValidaObservacionObligatoria {
    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));
    private final PedidoService pedidoService;
    private final CompanyService companyService;
    private final ProductoService productoService;
    private final VendedorService vendedorService;

    private final CobrosService cobrosService;

    private final ClientesService clientesService;

    private final DescripcionesObligatoriasService descripcionesObligatoriasService;

    public PedidoThymeleafController(PedidoService pedidoService, CompanyService companyService, ProductoService productoService, VendedorService vendedorService, CobrosService cobrosService, ClientesService clientesService, DescripcionesObligatoriasService descripcionesObligatoriasService) {
        this.pedidoService = pedidoService;
        this.companyService = companyService;
        this.productoService = productoService;
        this.vendedorService = vendedorService;
        this.cobrosService = cobrosService;
        this.clientesService = clientesService;
        this.descripcionesObligatoriasService = descripcionesObligatoriasService;
    }

    @GetMapping()
    public ModelAndView menuPedidos() {
        ModelAndView mav = new ModelAndView("./pedido/pedidos-principal");
        List<Company> all = companyService.findAll();
        mav.addObject("companies", all);
        return mav;
    }

    @GetMapping("/pedidos")
    public ModelAndView allPedidos() {
        ModelAndView mav = new ModelAndView("./pedido/pedidos-chequeo");

        Map<Integer, String> companies = companyService.findAll().stream().collect(Collectors.toMap(Company::getId, Company::getAbreviatura));

        Map<Integer, String> estados = new HashMap<>();
        estados.put(1,"PENDTE");
        estados.put(3,"CHk/BOD");

        Map<Integer, String> vendedores = vendedorService.findAll().stream()
                .collect(Collectors.toMap(Vendedor::getId, Vendedor::getNombreVendedor));

        List<Pedido> allIngresadoChequeado = pedidoService.findAllIngresadoChequeado();

        Set<Long> clientesPedido = allIngresadoChequeado.stream()
                .map(p->Long.valueOf(p.getIdcliente()))
                .collect(Collectors.toSet());

        Map<Long, String> clientesPedidoMap = clientesService.findAllByIdIn(clientesPedido)
                .stream()
                .collect(Collectors.toMap(Clientes::getId, Clientes::getNombre));

        List<VistaPedidosEnSala> list = allIngresadoChequeado.stream().map(p -> {

            int cia= p.getCia();
            String ciaStr = companies.getOrDefault(cia,"XxX");
            String fechaPedido = p.getFechaingreso().format(DateTimeFormatter.ofPattern("MM/dd HH:mm"));
            String pedidoNumero = p.getNumeroorden()+"";
            String cliente = clientesPedidoMap.getOrDefault(Long.valueOf(p.getIdcliente()),"XxX");
            String vendedor = vendedores.getOrDefault(p.getIdvendedor(),"xXx");
            String total = cambioFormatoAEstandar(p.getTotal().toString());
            String estado = estados.getOrDefault(p.getEstado(),"XxX");

            return new VistaPedidosEnSala(
                    cia,ciaStr,fechaPedido,pedidoNumero,cliente,vendedor,total,estado
            );
        }).toList();

        mav.addObject("pedidos", list);
        mav.addObject("conteo", list.size());
        mav.addObject("ahora", LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm a")));
        return mav;
    }
    @GetMapping("/cia")
    public ModelAndView getAllPedidos(
            @RequestParam int cia,
            HttpServletRequest request
    ) {
        ModelAndView mav = new ModelAndView("./pedido/pedidos-list");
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
            @RequestParam(required = false)  String url,
//            @ModelAttribute String url,
            HttpServletRequest request
    ) {
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (cia == null) {
            return new ModelAndView("redirect:/pedido");
        }

        ModelAndView mav = new ModelAndView("./pedido/pedidos-crear");

        if(url !=null){
            mav.addObject("url", url);
        }


        mav.addObject("vendedores", vendedorService.findAllByCia(cia));

        mav.addObject("detalleFinal", InformacionPedido.of(null, CondicionPago.CONTADO.getVal(), -1,  TipoCompra.CP.getVal(), "", ""));

        if (codigoProducto != null && !codigoProducto.isEmpty()) {

            Producto bd = null;

            if(codigoProducto.contains(";")){
                String[] split = codigoProducto.split(";");
                codigoProducto = split[1];
                bd = productoService.getProducto(codigoProducto);
            }else{
                bd = productoService.getProducto(codigoProducto, cia);
            }

            if (bd != null) {
                detalle = new ProductoSolicitudTh(
                        bd.getId(),
                        bd.getCodigo(),
                        bd.getDescripcion(),
                        detalle.cantidad(),
                        bd.getPrecio1().toString(), bd.getPrecio2().toString(), bd.getPrecio3().toString(), bd.getPrecio4().toString(), bd.getPrecio5().toString(),
                        detalle.precioElegido(),
                        detalle.precioVendido(),
                        bd.getPreciocompra(),
                        bd.getCategoria().getObservacionObligatoria(),
                        detalle.obs(),
                        detalle.precioDiferente());
            }else{
                detalle = new ProductoSolicitudTh(null, null, "Codigo no se encuentra, usar listado!", null, "0.00", "0.00", "0.00", "0.00", "0.00", 0,null, null, false,null, null);
            }
        } else {
            detalle = new ProductoSolicitudTh(null, null, null, null, "0.00", "0.00", "0.00", "0.00", "0.00", 0,null, null, false,null, null);
        }

        mav.addObject("detalle", detalle);

        BigDecimal total = obtenerCarrito(request).stream().map(ProductoSolicitudTh::total).reduce(BigDecimal.ZERO, (st, ele) -> st.add(ele));

        ValoresFactura v = valoresFactura(total);
        mav.addObject("totalFactura", cambioFormatoAEstandar(v.total().toString()));
        mav.addObject("subTotal", cambioFormatoAEstandar(v.subTotal().toString()));
        mav.addObject("isv", cambioFormatoAEstandar(v.isv().toString()));
        return mav;
    }

    @GetMapping("limpiar")
    public ModelAndView limpiarPedido(
            HttpServletRequest request
    ){
        ModelAndView mav = new ModelAndView("redirect:/pedido/crearPedido");
        guardarCarrito(new ArrayList<>(),request);
        return mav;
    }


    private BigDecimal obtenerPrecio(Integer precioElegido, String precioDiferente, Producto bd) {

        if(!isNull(precioDiferente) && !precioDiferente.isEmpty()){
            return new BigDecimal(precioDiferente);
        }

        if (precioElegido == 1) {
            return bd.getPrecio1();
        }
        if (precioElegido == 2) {
            return bd.getPrecio2();
        }
        if (precioElegido == 3) {
            return bd.getPrecio3();
        }
        if (precioElegido == 4) {
            return bd.getPrecio4();
        }
        return bd.getPrecio5();
    }


    @PostMapping("/detalle")
    public ModelAndView agregarCarrito(
            @ModelAttribute ProductoSolicitudTh detalle,
            HttpServletRequest request,
            RedirectAttributes redirectAttrs
    ) {
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (cia == null) {
            return new ModelAndView("redirect:/pedido");
        }
        ModelAndView mav = new ModelAndView("redirect:/pedido/crearPedido");

        if(isNull(detalle.idProducto())){
            mensajeErrorDetalle(mav, redirectAttrs, "Debe elegir un producto", TipoMensaje.WARNING, detalle);
            return mav;
        }

        if (detalle.cantidad() <= 0) {
            mensajeErrorDetalle(mav, redirectAttrs, "Debe ingresar una cantidad valida", TipoMensaje.WARNING, detalle);
            return mav;
        }

        if (isNull(detalle.precioElegido())) {
            if (isNull(detalle.precioDiferente()) || detalle.precioDiferente().isEmpty()) {
                mensajeErrorDetalle(mav, redirectAttrs, "Debe ingresar un precio valido!", TipoMensaje.WARNING, detalle);
                return mav;
            }
        }

        ModelAndView validarCodigosBateria = validar(
                detalle,
                mav,
                redirectAttrs,
                descripcionesObligatoriasService
        );
        if(!isNull(validarCodigosBateria)){
            return validarCodigosBateria;
        }


//        if(detalle.observacionObligatoria()){
//            String[] split = detalle.obs().split(",");
//            Set<String> codigos;
//
//            try{
//                codigos = Set.of(split);
//            }catch (Exception e){
//                mensajeErrorDetalle(mav, redirectAttrs, "Debe ingresar los codigos sin repetir de cada producto, separados por coma cuando la cantidad es mayor a 1", TipoMensaje.WARNING, detalle);
//                return mav;
//            }
//
//            if(detalle.cantidad()!=codigos.size()){
//                mensajeErrorDetalle(mav, redirectAttrs, "Debe ingresar los codigos de cada producto, separados por coma cuando la cantidad es mayor a 1", TipoMensaje.WARNING, detalle);
//                return mav;
//            }
//
//            List<DescripcionesObligatorias> yaVendidos = descripcionesObligatoriasService.productosVendidos(codigos);
//            System.out.println(yaVendidos);
//        }

        ArrayList<ProductoSolicitudTh> carrito = obtenerCarrito(request);

        for (ProductoSolicitudTh act : carrito) {
            if (act.idProducto().equals(detalle.idProducto())) {
                mensajeErrorDetalle(mav, redirectAttrs, "Producto ya existe en listado!", TipoMensaje.WARNING, detalle);
                return mav;
            }
        }

        Producto productoBD = productoService.getProducto(detalle.idProducto()+"");

        if (isNull(productoBD)) {
            mensajeErrorDetalle(mav, redirectAttrs, "Codigo no existe!", TipoMensaje.WARNING, detalle);
            return mav;
        }

        if (detalle.cantidad() > productoBD.getExistenciaDisponible()) {
            mensajeErrorDetalle(mav, redirectAttrs, "No se tiene suficiente existencia!", TipoMensaje.WARNING, detalle);
            return mav;
        }

        BigDecimal precioVendido=obtenerPrecio(detalle.precioElegido(),detalle.precioDiferente(),productoBD);

        if (precioVendido.compareTo(productoBD.getPreciocompra()) < 0) {
            mensajeErrorDetalle(mav, redirectAttrs, "Problema con el precio de venta!", TipoMensaje.WARNING, detalle);
            return mav;
        }
        carrito.add(new ProductoSolicitudTh(
                productoBD.getId(),
                detalle.codigoProducto(),
                productoBD.getDescripcion(),
                detalle.cantidad(),
                detalle.precio1(),
                detalle.precio2(),
                detalle.precio3(),
                detalle.precio4(),
                detalle.precio5(),
                detalle.precioElegido(),
                precioVendido,
                productoBD.getPreciocompra(),
                detalle.observacionObligatoria(),
                isNull(detalle.obs())?"":detalle.obs(),
                detalle.precioDiferente())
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
            @RequestParam(required = false, defaultValue = "0") int idCliente,
            HttpServletRequest request,
            RedirectAttributes redirectAttrs
    ) {
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (cia == null) {
            return new ModelAndView("redirect:/pedido");
        }



        ModelAndView mav = new ModelAndView("redirect:/pedido/crearPedido");

        if (detalleFinal.getIdVendedor() == -1) {
            mensajeErrorDetalle(redirectAttrs,"Debe elegir un vendedor!",TipoMensaje.WARNING);
            return mav;
        }

        log.infoGreen("idCliente->"+idCliente);
        if(idCliente == 0 ){
            Integer x = buscarConsumidorFinal(cia,clientesService,redirectAttrs);
            if(isNull(x)){
                return mav;
            }
            idCliente =  x;
        }



        ArrayList<ProductoSolicitudTh> carrito = obtenerCarrito(request);

        if (carrito.isEmpty()) {
            mensajeErrorDetalle(redirectAttrs,"No hay productos elegidos!",TipoMensaje.INFO);
            return mav;
        }



        DatosGuardado guardado = pedidoService.guardarPedido(
                carrito,
                detalleFinal,
                cia,
                idCliente
        );


        if (guardado.errores().isEmpty()) {
            String format = MessageFormat.format("/pedido/reportes/orden/{0}/{1}/{2}", guardado.pedido()+"", guardado.usuario(), guardado.cia());
            mav.addObject("url",format);
            mensajeErrorDetalle(redirectAttrs,"Exito!",TipoMensaje.SUCCESS);
//            redirectAttrs
//                    .addFlashAttribute("mensaje", "Exito!")
//                    .addFlashAttribute("clase", TipoMensaje.SUCCESS.getData());
            guardarCarrito(new ArrayList<>(), request);
        }else {
            mensajeErrorDetalle(redirectAttrs, guardado.errores().toString(),TipoMensaje.WARNING);
//            redirectAttrs
//                    .addFlashAttribute("mensaje", guardado.toString())
//                    .addFlashAttribute("clase", TipoMensaje.WARNING.getData());
        }

        return mav;
    }

    @Value("${report.path}")
    private String reportPath;

    @GetMapping("/reportes/orden/{pedido}/{us}/{cia}")
    public ResponseEntity<InputStreamResource> imprimirPedido(
            @PathVariable int pedido,
            @PathVariable int us,
            @PathVariable int cia

    ) throws JRException, SQLException, IOException {
        cobrosService.generateOrder1(pedido,us,cia) ;
        String filename = "orden.pdf";
        String filePath = reportPath + filename;
        File file = new File(filePath);
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=" + filename);

        InputStreamResource resource = new InputStreamResource(new FileInputStream(file));

        return ResponseEntity.ok()
                .headers(headers)
                .contentLength(file.length())
                .contentType(MediaType.parseMediaType("application/pdf"))
                .body(resource);
    }



    @GetMapping("/ver-pedido")
    public ModelAndView verPedido(
            @RequestParam int id,
            HttpServletRequest request
    ){
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (cia == null) {
            return new ModelAndView("redirect:/pedido");
        }

        ModelAndView mav = new ModelAndView("./pedido/pedidos-ver");

        PedidoResponse pedido = pedidoService.traerFullPedido(id,cia);
        mav.addObject("pedido", pedido);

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

//    private void mensajeErrorDetalle(RedirectAttributes redirectAttrs, String mensaje, TipoMensaje tipoMensaje) {
//        redirectAttrs
//                .addFlashAttribute("mensaje", mensaje)
//                .addFlashAttribute("clase", tipoMensaje.getData());
//    }
//
//
//    private void mensajeErrorDetalle(ModelAndView mav, RedirectAttributes redirectAttrs, String mensaje, TipoMensaje tipoMensaje, ProductoSolicitudTh producto) {
//        redirectAttrs
//                .addFlashAttribute("mensaje", mensaje)
//                .addFlashAttribute("clase", tipoMensaje.getData());
//
//
//        mav.addObject("codigoProducto", producto.codigoProducto());
//        mav.addObject("cantidad", producto.cantidad());
//        mav.addObject("precio", producto.precioVendido());
//        mav.addObject("obs", producto.obs());
//    }

}
