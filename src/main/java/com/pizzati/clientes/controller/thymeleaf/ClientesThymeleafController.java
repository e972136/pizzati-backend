package com.pizzati.clientes.controller.thymeleaf;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pizzati.clientes.entity.*;
import com.pizzati.clientes.entity.dao.*;
import com.pizzati.clientes.entity.vistas.VistaClientesSaldo;
import com.pizzati.clientes.services.*;
import com.pizzati.clientes.utilities.LoggerColor;
import com.pizzati.clientes.utilities.TipoMensaje;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.pizzati.clientes.utilities.MetodosGenerales.cambioFormatoAEstandar;
import static com.pizzati.clientes.utilities.MetodosGenerales.valoresFactura;
import static java.util.Objects.isNull;

@Controller
@RequestMapping("/cliente")
public class ClientesThymeleafController {
    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));
    private final CompanyService companyService;
    private final ClientesService clientesservice;
    private final VendedorService vendedorService;

    private final GiraService giraService;

    private final DepartamentoService departamentoService;

    private final CiudadeService ciudadeService;

    private final FacturaService facturaService;

    public ClientesThymeleafController(CompanyService companyService, ClientesService clientesservice, VendedorService vendedorService, GiraService giraService, DepartamentoService departamentoService, CiudadeService ciudadeService, FacturaService facturaService) {
        this.companyService = companyService;
        this.clientesservice = clientesservice;
        this.vendedorService = vendedorService;
        this.giraService = giraService;
        this.departamentoService = departamentoService;
        this.ciudadeService = ciudadeService;
        this.facturaService = facturaService;
    }


    @GetMapping()
    public ModelAndView inicio(
    )
    {
        ModelAndView mav = new ModelAndView("./cliente/principal");
        List<Company> all = companyService.findAll();
        mav.addObject("companies", all);
        return mav;
    }

    @GetMapping("/cia")
    public ModelAndView listarClientes(
            @RequestParam(required = false) String busqueda,
            @RequestParam(required = false) String gira,
            @PageableDefault(size = 20,sort = "nombre",direction = Sort.Direction.ASC) Pageable page,
            HttpServletRequest request
    ){
//        log.infoGreen("listarClientes");

        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (cia == null) {
            return new ModelAndView("redirect:/");
        }

        ModelAndView mav = new ModelAndView("./cliente/clientes-list");
//        Company company = companyService.findById(cia);
//        request.getSession().setAttribute("cia", cia);
//        request.getSession().setAttribute("ciaNombre", company.getCompany());

        Page<ClientesListado> allByCia;

        if(isNull(gira) || gira.isEmpty()){
            allByCia = clientesservice.obtenerListadoClientes(busqueda, cia,page);
        }else{
            allByCia = clientesservice.obtenerListadoClientesPorGira(busqueda, cia,gira,page);
        }

        Map<Long, VistaClientesSaldo> infoSaldoClientes = clientesservice.findAllByCiaOrderByNombre(cia)
                .stream()
                .collect(Collectors.toMap(e -> e.getId(), Function.identity()));

        Page<ClientesListadoSaldo> map = allByCia.map(e -> ClientesListadoSaldo.fromEntity(e, infoSaldoClientes.get(Long.valueOf(e.id()))));


        List<String> giras = clientesservice.obtenerGirasPorCia(cia);

        mav.addObject("clientes",map);
        mav.addObject("giras",giras);
        mav.addObject("cia",cia);
        return mav;
    }



    @GetMapping("/pago/{id}")
    public ModelAndView pagoRecibo(
            @PathVariable Long id,
            HttpServletRequest request
    ){
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (cia == null) {
            return new ModelAndView("redirect:/");
        }

        Optional<Clientes> clienteById = clientesservice.findClienteById(id);
        if(clienteById.isEmpty()){
            return new ModelAndView("redirect:/");
        }
        Clientes clientes = clienteById.get();


        ClienteReciboPago reciboPago = new ClienteReciboPago(clientes,"100");

        List<FacturasPorCliente> facturasClientes = facturaService.findAllByIdClienteOrderByFechafacturaDesc(id)
                .stream()
                .filter(f->f.getSaldo().compareTo(BigDecimal.ZERO)>0)
                .map(FacturasPorCliente::new)
                .toList();



        ModelAndView mav = new ModelAndView("./cliente/clientes-pago");
        List<Opciones> vendedores = vendedorService.findAllByCia(cia)
                .stream()
                .map(e->new Opciones(e.getId()+"",e.getNombreVendedor()))
                .toList();

        mav.addObject("vendedores",vendedores);
        mav.addObject("reciboPago",reciboPago);
        mav.addObject("facturasClientes",facturasClientes);
        return mav;
    }


    @GetMapping("/editar/{id}")
    public ModelAndView editarClienteFormulario(
            @PathVariable Long id
    ){
        log.infoRed("/editar/"+id);
        ModelAndView mav = new ModelAndView("./cliente/clientes-editar");

        ClientesWebDao clientesResponse = clientesservice.findClienteById(id)

//                .map(e->ClientesWebDao.of(e.getId(),e.getNombre(),e.getRtn(),e.getDireccion(),e.getGira(),e.getDepartamento(),e.getCiudad(),e.getLimite(),e.getCia()))
                .map(e->toClienteWeb(e))
                .orElse(null);
        List<Departamento> departamentos = departamentoService.findAll();
        List<Ciudad> ciudades = ciudadeService.findAllByIdDepartamento(clientesResponse.getDepartamento());
        List<Ciudad> ciudadesTodas = ciudadeService.findAll();
        List<Gira> giras = giraService.findAllByCia(clientesResponse.getCia())
                .stream().sorted(Comparator.comparing(Gira::getGira))
                .toList();


        List<FacturasPorCliente> facturasClientes = facturaService.findAllByIdClienteOrderByFechafacturaDesc(id)
                .stream()
                .map(e-> new FacturasPorCliente(e))
                .limit(10).toList();

        OptionalDouble average = facturasClientes.stream().filter(e -> e.diasPago >= 0).mapToInt(e -> e.getDiasPago()).average();
        Double diasPromedio = 0.0;
        if(average.isPresent())
        {
            diasPromedio = average.getAsDouble();
        }

        BigDecimal saldoTotal = facturasClientes.stream().map(e -> new BigDecimal(e.getSaldo().replace(",","")))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        //BigDecimal reduce = ventas.stream().map(VendedorVentasDto::getVenta).reduce(BigDecimal.ZERO, (subtotal, element) -> subtotal.add(element));

        mav.addObject("giras", giras);
        mav.addObject("departamentos", departamentos);
        mav.addObject("cliente",clientesResponse);
        mav.addObject("ciudades",ciudades);
        mav.addObject("ciudadesTodas",ciudadesTodas);
        mav.addObject("facturasClientes",facturasClientes);
        mav.addObject("saldoTotal",cambioFormatoAEstandar(saldoTotal.toString()));
        mav.addObject("diasPromedio",cambioFormatoAEstandar(diasPromedio+""));
        //guardar , guardar y regresar, regresar

        return mav;
    }

    private ClientesWebDao toClienteWeb(Clientes e) {
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES,false);
        ClientesWebDao clientesWebDao = null;

        try{
            clientesWebDao = mapper.readValue(mapper.writeValueAsString(e),ClientesWebDao.class );
        } catch (JsonMappingException ex) {
            log.info(ex.toString());
//            throw new RuntimeException(ex);
        } catch (JsonProcessingException ex) {
            log.info(ex.toString());
//            throw new RuntimeException(ex);
        }
        return clientesWebDao;
    }


    @GetMapping("/venta-credito")
    public ModelAndView ventaCredito(
            @PageableDefault(size = 10,sort = "id",direction  = Sort.Direction.DESC) Pageable page,
            @RequestParam(required = false) String busqueda,
            HttpServletRequest request
    ){
        log.infoRed("/venta-credito");
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (cia == null) {
            return new ModelAndView("redirect:/pedido");
        }

        ModelAndView mav = new ModelAndView("./cliente/clientes-venta-credito");

        BigDecimal total = obtenerCarrito(request).stream().map(ProductoSolicitudTh::total).reduce(BigDecimal.ZERO, (st, ele) -> st.add(ele));
        ValoresFactura v = valoresFactura(total);


        Page<ClientesResponse> clientes = null;
        if(isNull(busqueda) || busqueda.isEmpty() ){
            clientes = clientesservice.findClientesCreditoByCia(cia,page);
        }else{
            clientes = clientesservice.findClientesCreditoByCiaAndBusqueda(cia,busqueda,page);
        }

        mav.addObject("vendedores", vendedorService.findAllByCia(cia));
        mav.addObject("clientes",clientes);
        mav.addObject("detalleFinal", InformacionPedido.of(null, "0", -1, 1, "", ""));
        mav.addObject("total", total);
        mav.addObject("totalFactura", cambioFormatoAEstandar(v.total().toString()));
        mav.addObject("subTotal", cambioFormatoAEstandar(v.subTotal().toString()));
        mav.addObject("isv", cambioFormatoAEstandar(v.isv().toString()));

        return mav;
    }

    @PostMapping("/guardar/{id}")
    public ModelAndView editarClienteAccion(
            @PathVariable Long id,
            @ModelAttribute("cliente") ClientesWebDao cliente,
            RedirectAttributes redirectAttrs,
            HttpServletRequest request
    ){

        Integer idUsuario = (Integer) request.getSession().getAttribute("idUsuario");
        if (idUsuario == null) {
            return new ModelAndView("redirect:/");
        }
        log.infoRed("/guardar/"+cliente.getId());
        clientesservice.updateClientesWeb(id,cliente,idUsuario);
        mensajeErrorDetalle(redirectAttrs, "Guardado "+cliente.getNombre(), TipoMensaje.WARNING);
        return new ModelAndView("redirect:/cliente/editar/"+id);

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

    private void mensajeErrorDetalle(RedirectAttributes redirectAttrs, String mensaje, TipoMensaje tipoMensaje) {
        redirectAttrs
                .addFlashAttribute("mensaje", mensaje)
                .addFlashAttribute("clase", tipoMensaje.getData());
    }

    @Data
    private static class FacturasPorCliente {
        String nombreVendedor;
        String fechaFactura;
        String fechaFacturaPago;
        int diasPago;
        String numeroFactura;
        String total;
        String saldo;

        public FacturasPorCliente(FacturaResponse e) {
            nombreVendedor = e.getIdVendedor().getNombreVendedor()+"";
            numeroFactura = e.getNumeroFactura();
            fechaFactura = e.getFechafactura().toString().substring(0,10);
            if(!isNull(e.getFechapago())){
                int milisecondsByDay = 86400000;
                diasPago=(int)((e.getFechapago().getTime()-e.getFechafactura().getTime()) / milisecondsByDay);
                fechaFacturaPago = e.getFechapago().toString().substring(0,10)+"("+diasPago+" dias)";
            }else{
                diasPago = -1;
                fechaFacturaPago = null;
            }

            total = cambioFormatoAEstandar(e.getTotal().toString());
            saldo = cambioFormatoAEstandar(e.getSaldo().toString());
        }
    }

    public record Opciones(
            String id,
            String opcion
    ){

    }


    @Data
    @NoArgsConstructor
    public class ClienteReciboPago{
            String clienteId;
            String nombre;
            String fechaRecibo;
            String numeroRecibo;
            String vendedorId;
            String descripcion;

            public ClienteReciboPago(Clientes c,String numeroRecibo)
            {
                this.clienteId = c.getId()+"";
                this.nombre = c.getNombre();
                this.fechaRecibo = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);
                this.numeroRecibo = numeroRecibo;
            }
    }

    public record ClientesListadoSaldo(
            String id,
            String nombre,
            String rtn,
            String cia,
            String ciudad,
            String departamento,
            String giraNombre,
            String vendedor,
            String saldoActual,
            int cantidadFacturasDeben
    ){
        public static ClientesListadoSaldo fromEntity(
                ClientesListado clientesListado,VistaClientesSaldo vistaClientesSaldo
        ){
            String saldoActual = "0.0";
            int cantidadFacturas = 0;
            if(!isNull(vistaClientesSaldo)) {
                saldoActual = cambioFormatoAEstandar(vistaClientesSaldo.getSaldoActual() + "");
                cantidadFacturas = vistaClientesSaldo.getCantidadFacturasDeben();
            }

            return new ClientesListadoSaldo(
                    clientesListado.id(),
                    clientesListado.nombre(),
                    clientesListado.rtn(),
                    clientesListado.cia(),
                    clientesListado.ciudad(),
                    clientesListado.departamento(),
                    clientesListado.giraNombre(),
                    clientesListado.vendedor(),
                    saldoActual,
                    cantidadFacturas
            );
        }
    }
}
