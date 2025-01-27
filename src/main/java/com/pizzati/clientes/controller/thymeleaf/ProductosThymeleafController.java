package com.pizzati.clientes.controller.thymeleaf;

import com.pizzati.clientes.entity.Company;
import com.pizzati.clientes.entity.Producto;
import com.pizzati.clientes.entity.Ubicacion;
import com.pizzati.clientes.entity.Usuario;
import com.pizzati.clientes.entity.dao.KardexWeb;
import com.pizzati.clientes.entity.dao.ProductoResponse;
import com.pizzati.clientes.entity.vistas.VistaProductosDisponibles;
import com.pizzati.clientes.repository.KardexRepository;
import com.pizzati.clientes.repository.UbicacionRepository;
import com.pizzati.clientes.services.CompanyService;
import com.pizzati.clientes.services.ProductoService;
import com.pizzati.clientes.services.UsuarioService;
import com.pizzati.clientes.services.VendedorService;
import com.pizzati.clientes.utilities.TipoDocumento;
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

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.Objects.isNull;

@Controller
@RequestMapping("/producto")
public class ProductosThymeleafController {
    private final ProductoService productoService;
    private final VendedorService vendedorService;

    private final UsuarioService usuarioService;

    private final UbicacionRepository ubicacionRepository;

    private final KardexRepository kardexRepository;
    private final CompanyService companyService;

    public ProductosThymeleafController(ProductoService productoService, VendedorService vendedorService, UsuarioService usuarioService, UbicacionRepository ubicacionRepository, KardexRepository kardexRepository, CompanyService companyService) {
        this.productoService = productoService;
        this.vendedorService = vendedorService;
        this.usuarioService = usuarioService;
        this.ubicacionRepository = ubicacionRepository;
        this.kardexRepository = kardexRepository;
        this.companyService = companyService;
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

    @GetMapping()
    public ModelAndView menuCompanias(){
        ModelAndView mav = new ModelAndView("./producto/productos-principal");
        List<Company> all = companyService.findAll();
        mav.addObject("companies", all);
        return mav;
    }

    @GetMapping("/info")
    public ModelAndView getProductInfo(
            @RequestParam(required = false) String busqueda,
            @PageableDefault(size = 25)
            @SortDefault.SortDefaults({
                    @SortDefault(sort = "descripcion", direction = Sort.Direction.ASC),
                    @SortDefault(sort = "existencia", direction = Sort.Direction.DESC)
            }) Pageable page,
            HttpServletRequest request
    ){
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (cia == null) {
            return new ModelAndView("redirect:/");
        }

        ModelAndView mav = new ModelAndView("./producto/productos-info");

        Page<Producto> productos;
        if(isNull(busqueda) || busqueda.isEmpty()){
            productos = productoService.findAllProductsByCia(cia,page);
        }else {
            productos = productoService.findAllProductsByCiaAndBusqueda(cia,busqueda,page);
        }

        mav.addObject("productos", productos);

        return mav;
    }

    @GetMapping("/ver-producto")
    public ModelAndView verProducto(
            @RequestParam int id,
            HttpServletRequest request
    ){
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (cia == null) {
            return new ModelAndView("redirect:/");
        }
        ProductoResponse producto = productoService.findById(id);
        Map<Integer, String> usuariosMap = usuarioService.getUsuarios().stream().collect(Collectors.toMap(Usuario::getCodUser, Usuario::getUser));
        Ubicacion ubicacion = ubicacionRepository.findById(producto.getUbicacion()).get();
        System.out.println(ubicacion.getUbicacion());
        List<KardexWeb> kardex =  kardexRepository
                .findAllByproductoIdOrderByFechaDesc(id).stream()
                .map(k->new KardexWeb(
                        k.getFecha().toString().substring(0,10),
                        k.getIdDocumento()+"",
                        TipoDocumento.TIPO_DOCUMENTO[k.getTipoDocumento()],
                        k.getSaldoActual()+"",
                        k.getCantidad()+"",
                        k.getSaldoFinal()+"",
                        usuariosMap.getOrDefault(k.getIdUsuario(),"N/A")
                ))
                .toList();

        ModelAndView mav = new ModelAndView("./producto/productos-ver");

        mav.addObject("producto", producto);
        mav.addObject("kardex", kardex);
        mav.addObject("ubicacion", ubicacion.getUbicacion());

        return mav;
    }

}
