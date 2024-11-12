package com.pizzati.clientes.controller.thymeleaf;

import com.pizzati.clientes.entity.Ciudad;
import com.pizzati.clientes.entity.Company;
import com.pizzati.clientes.entity.Departamento;
import com.pizzati.clientes.entity.Gira;
import com.pizzati.clientes.entity.dao.*;
import com.pizzati.clientes.services.*;
import com.pizzati.clientes.utilities.LoggerColor;
import com.pizzati.clientes.utilities.TipoMensaje;
import lombok.Data;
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
import java.text.DateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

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

    @GetMapping("/cia/{cia}")
    public ModelAndView listarClientes(
            @PathVariable int cia,
            @RequestParam(required = false) String busqueda,
            @RequestParam(required = false) String gira,
            @PageableDefault(size = 20,sort = "nombre",direction = Sort.Direction.ASC) Pageable page,
            HttpServletRequest request
    ){
        log.infoGreen("listarClientes");

        ModelAndView mav = new ModelAndView("./cliente/clientes-list");
        Company company = companyService.findById(cia);
        request.getSession().setAttribute("cia", cia);
        request.getSession().setAttribute("ciaNombre", company.getCompany());

        Page<ClientesListado> allByCia;

        if(isNull(gira) || gira.isEmpty()){
            allByCia = clientesservice.obtenerListadoClientes(busqueda, cia,page);
        }else{
            allByCia = clientesservice.obtenerListadoClientesPorGira(busqueda, cia,gira,page);
        }

        List<String> giras = clientesservice.obtenerGirasPorCia(cia);

        mav.addObject("clientes",allByCia);
        mav.addObject("giras",giras);
        mav.addObject("cia",cia);
        return mav;
    }

    @GetMapping("/editar/{id}")
    public ModelAndView editarClienteFormulario(
            @PathVariable Long id
    ){
        log.infoRed("/editar/{id}"+id);
        ModelAndView mav = new ModelAndView("./cliente/clientesEditar");

        ClientesWebDao clientesResponse = clientesservice.findById(id)
                .map(e->ClientesWebDao.of(e.getId(),e.getNombre(),e.getRtn(),e.getDireccion(),e.getGira(),e.getDepartamento(),e.getCiudad(),e.getLimite(),e.getCia()))
                .orElse(null);
        List<Departamento> departamentos = departamentoService.findAll();
        List<Ciudad> ciudades = ciudadeService.findAllByIdDepartamento(clientesResponse.getDepartamento());
        List<Ciudad> ciudadesTodas = ciudadeService.findAll();
        List<Gira> giras = giraService.findAllByCia(clientesResponse.getCia())
                .stream().sorted((e,f)->e.getGira().compareTo(f.getGira()))
                .toList();


        List<FacturasPorCliente> facturasClientes = facturaService.findAllByIdClienteOrderByFechafacturaDesc(id)
                .stream()
                .map(e->new FacturasPorCliente(e))
                .limit(10).toList();

        System.out.println(facturasClientes);

        BigDecimal saldoTotal = facturasClientes.stream().map(e -> new BigDecimal(e.getSaldo().replace(",","")))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println(saldoTotal);

        //BigDecimal reduce = ventas.stream().map(VendedorVentasDto::getVenta).reduce(BigDecimal.ZERO, (subtotal, element) -> subtotal.add(element));



        mav.addObject("giras", giras);
        mav.addObject("departamentos", departamentos);
        mav.addObject("cliente",clientesResponse);
        mav.addObject("ciudades",ciudades);
        mav.addObject("ciudadesTodas",ciudadesTodas);
        mav.addObject("facturasClientes",facturasClientes);
        mav.addObject("saldoTotal",cambioFormatoAEstandar(saldoTotal.toString()));
        //guardar , guardar y regresar, regresar

        return mav;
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
            RedirectAttributes redirectAttrs
    ){
        log.infoRed("/guardar/{id}"+cliente.toString());
        clientesservice.updateClientesWeb(id,cliente);
        mensajeErrorDetalle(redirectAttrs, "Guardado "+cliente.getNombre(), TipoMensaje.WARNING);
        return new ModelAndView("redirect:/cliente/editar/"+id);

    }


//    @GetMapping("/crear/{cia}")
//    public String crearClienteFormulario(Model modelo,@PathVariable Integer cia){
//        System.err.println(cia);
//        ClientesRequest cliente=new ClientesRequest();
//     cliente.setCia(cia);
//        modelo.addAttribute("cliente",cliente);
//
//        return "clientesCrear";
//    }
//
//
//    @PostMapping("/crear")
//    public String crearClienteAccion(@ModelAttribute("cliente") ClientesRequest cliente,@ModelAttribute("cia") Integer cia){
//
//        System.err.println("entró");
//        cliente.setCia(cia);
//        clientesservice.saveClientes(cliente);
//        return "redirect:/"+cia;
//    }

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
    private class FacturasPorCliente {
        String nombreVendedor;
        String fechaFactura;
        String numeroFactura;
        String total;
        String saldo;

        public FacturasPorCliente(FacturaResponse e) {
            nombreVendedor = e.getIdVendedor().getNombreVendedor()+"";
            numeroFactura = e.getNumeroFactura();
            fechaFactura = e.getFechafactura().toString().substring(0,10);
            total = cambioFormatoAEstandar(e.getTotal().toString());
            saldo = cambioFormatoAEstandar(e.getSaldo().toString());
        }
    }
}
