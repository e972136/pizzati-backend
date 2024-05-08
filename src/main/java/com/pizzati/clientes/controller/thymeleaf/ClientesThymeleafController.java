package com.pizzati.clientes.controller.thymeleaf;

import com.pizzati.clientes.entity.dao.*;
import com.pizzati.clientes.services.ClientesService;
import com.pizzati.clientes.services.VendedorService;
import com.pizzati.clientes.utilities.LoggerColor;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static com.pizzati.clientes.utilities.MetodosGenerales.cambioFormatoAEstandar;
import static com.pizzati.clientes.utilities.MetodosGenerales.valoresFactura;
import static java.util.Objects.isNull;

@Controller
@RequestMapping("/cliente")
public class ClientesThymeleafController {
    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));
    private final ClientesService clientesservice;
    private final VendedorService vendedorService;

    public ClientesThymeleafController(ClientesService clientesservice, VendedorService vendedorService) {
        this.clientesservice = clientesservice;
        this.vendedorService = vendedorService;
    }


    @GetMapping()
    public ModelAndView inicio(
    )
    {
        ModelAndView mav = new ModelAndView("./cliente/principal");
        return mav;
    }

    @GetMapping("/cia/{cia}")
    public ModelAndView listarClientes(
            @PathVariable int cia,
            @RequestParam(required = false) String busqueda,
            @RequestParam(required = false) String gira,
            @PageableDefault(size = 20,sort = "nombre",direction = Sort.Direction.ASC) Pageable page
    ){
        log.infoGreen("listarClientes");

        ModelAndView mav = new ModelAndView("./cliente/clientes-list");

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
    public ModelAndView editarClienteFormulario(@PathVariable Long id
//            , Model modelo
    ){
        ModelAndView mav = new ModelAndView("./cliente/clientesEditar");
        mav.addObject("cliente",clientesservice.findById(id).orElse(null));
        return mav;
    }

    @GetMapping("/venta-credito")
    public ModelAndView ventaCredito(
            @PageableDefault(size = 10,sort = "id",direction  = Sort.Direction.DESC) Pageable page,
            @RequestParam(required = false) String busqueda,
            HttpServletRequest request
    ){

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

//    @PostMapping("/editar/{id}")
//    public String editarClienteAccion(@PathVariable Long id,@ModelAttribute("cliente") ClientesRequest cliente){
//        System.out.println(cliente);
//        System.out.println(id);
//        clientesservice.updateClientes(id,cliente);
//        return "redirect:/"+cliente.getCia();
//    }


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
}
