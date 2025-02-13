package com.pizzati.clientes.controller.thymeleaf;

import com.pizzati.clientes.entity.Company;
import com.pizzati.clientes.services.CompanyService;
import com.pizzati.clientes.services.UsuarioService;
import com.pizzati.clientes.utilities.LoggerColor;
import com.pizzati.clientes.utilities.TipoMensaje;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.List;

import static com.pizzati.clientes.utilities.MetodosGeneralesWeb.mensajeErrorDetalle;


@RestController
public class MenuPrincipalThymelafController {

    private final String NO_TIENE_PERMISO_PARA_ESTA_SECCION = "No tiene permiso para esta seccion";

    private final UsuarioService usuarioService;


    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));
    private final CompanyService companyService;

    public MenuPrincipalThymelafController(UsuarioService usuarioService, CompanyService companyService) {
        this.usuarioService = usuarioService;
        this.companyService = companyService;
    }

    @GetMapping()
    public ModelAndView inicio(
    )
    {
        ModelAndView mav = new ModelAndView("./menu/menu-principal");
        List<Company> all = companyService.findAll();
        mav.addObject("companies", all);
        mav.addObject("credencial", new Credencial());
        return mav;
    }

    @PostMapping("/ingreso")
    public ModelAndView ingresarSistema(
            @RequestParam int cia,
            @ModelAttribute Credencial credencial,
            HttpServletRequest request,
            RedirectAttributes redirectAttrs
    ){
        int valida = usuarioService.validacion_usuario(credencial.usuario, credencial.clave, cia);

        if(valida==0){
            ModelAndView mav = new ModelAndView("redirect:/");
            mensajeErrorDetalle(redirectAttrs, "Problemas de autenticacion", TipoMensaje.WARNING);
            return mav;
        }

        valida=usuarioService.getIdUserByCia(credencial.usuario,cia);


        if(!usuarioService.tienePermiso(valida,cia,1)){
            ModelAndView mav = new ModelAndView("redirect:/");
            mensajeErrorDetalle(redirectAttrs, NO_TIENE_PERMISO_PARA_ESTA_SECCION, TipoMensaje.WARNING);
            return mav;
        }

        Company byId = companyService.findById(cia);
        request.getSession().setAttribute("cia", byId.getId());
        request.getSession().setAttribute("ciaNombre", byId.getCompany());
        request.getSession().setAttribute("idUsuario", valida);
        ModelAndView mav = new ModelAndView("redirect:/menu");
        return mav;
    }

    @GetMapping("/menu")
    public ModelAndView menuPrincipal(
            HttpServletRequest request
    ){
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (cia == null) {
            return new ModelAndView("redirect:/");
        }

        ModelAndView mav = new ModelAndView("./menu/menu-pantalla");
        return mav;
    }

    @GetMapping("/opcion/{opc}")
    public ModelAndView menuOpcion(
            @PathVariable int opc,
            HttpServletRequest request,
            RedirectAttributes redirectAttrs
    ){
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (cia == null) {
            return new ModelAndView("redirect:/");
        }
        Integer idUsuario = (Integer) request.getSession().getAttribute("idUsuario");
//        log.infoBlue(idUsuario+"");
        switch (opc){
            case 1:{
                if(!usuarioService.tienePermiso(idUsuario,cia,2)){
                    mensajeErrorDetalle(redirectAttrs, NO_TIENE_PERMISO_PARA_ESTA_SECCION, TipoMensaje.DANGER);
                    return new ModelAndView("redirect:/menu");
                }
                return new ModelAndView("redirect:/cliente/cia");
            }
            case 2:{
               // agregar movimientos de producto <> = {}
                if(!usuarioService.tienePermiso(idUsuario,cia,3)){
                    mensajeErrorDetalle(redirectAttrs, NO_TIENE_PERMISO_PARA_ESTA_SECCION, TipoMensaje.DANGER);
                    return new ModelAndView("redirect:/menu");
                }
                return new ModelAndView("redirect:/producto/info");
            }
            case 3:{
                if(!usuarioService.tienePermiso(idUsuario,cia,4)){
                    mensajeErrorDetalle(redirectAttrs, NO_TIENE_PERMISO_PARA_ESTA_SECCION, TipoMensaje.DANGER);
                    return new ModelAndView("redirect:/menu");
                }
                return new ModelAndView("redirect:/vendedor/cia");
            }
            case 4:{
                if(!usuarioService.tienePermiso(idUsuario,cia,5)){
                    mensajeErrorDetalle(redirectAttrs, NO_TIENE_PERMISO_PARA_ESTA_SECCION, TipoMensaje.DANGER);
                    return new ModelAndView("redirect:/menu");
                }
                mensajeErrorDetalle(redirectAttrs, "Opcion Ventas", TipoMensaje.WARNING);
                break;
//                return new ModelAndView("redirect:/vendedor/cia");
            }
            case 5:{
                if(!usuarioService.tienePermiso(idUsuario,cia,6)){
                    mensajeErrorDetalle(redirectAttrs, NO_TIENE_PERMISO_PARA_ESTA_SECCION, TipoMensaje.DANGER);
                    return new ModelAndView("redirect:/menu");
                }
                mensajeErrorDetalle(redirectAttrs, "Opcion Bancos", TipoMensaje.WARNING);
                break;
//                return new ModelAndView("redirect:/vendedor/cia");
            }
            case 6:{
                if(!usuarioService.tienePermiso(idUsuario,cia,7)){
                    mensajeErrorDetalle(redirectAttrs, NO_TIENE_PERMISO_PARA_ESTA_SECCION, TipoMensaje.DANGER);
                    return new ModelAndView("redirect:/menu");
                }
                mensajeErrorDetalle(redirectAttrs, "Opcion Configuraciones", TipoMensaje.WARNING);
                break;
//                return new ModelAndView("redirect:/vendedor/cia");
            }
            case 7:{
                if(!usuarioService.tienePermiso(idUsuario,cia,8)){
                    mensajeErrorDetalle(redirectAttrs, NO_TIENE_PERMISO_PARA_ESTA_SECCION, TipoMensaje.DANGER);
                    return new ModelAndView("redirect:/menu");
                }
                mensajeErrorDetalle(redirectAttrs, "Opcion reportes", TipoMensaje.WARNING);
                break;
//                return new ModelAndView("redirect:/vendedor/cia");
            }
            case 8:{
                if(!usuarioService.tienePermiso(idUsuario,cia,9)){
                    mensajeErrorDetalle(redirectAttrs, NO_TIENE_PERMISO_PARA_ESTA_SECCION, TipoMensaje.DANGER);
                    return new ModelAndView("redirect:/menu");
                }
                return new ModelAndView("redirect:/chequeo");
            }
            case 9:{
                if(!usuarioService.tienePermiso(idUsuario,cia,146)){
                    mensajeErrorDetalle(redirectAttrs, NO_TIENE_PERMISO_PARA_ESTA_SECCION, TipoMensaje.DANGER);
                    return new ModelAndView("redirect:/menu");
                }
                mensajeErrorDetalle(redirectAttrs, "Opcion proveedores", TipoMensaje.WARNING);
                break;
//                return new ModelAndView("redirect:/vendedor/cia");
            }
            case 10:{
                if(!usuarioService.tienePermiso(idUsuario,cia,146)){
                    mensajeErrorDetalle(redirectAttrs, NO_TIENE_PERMISO_PARA_ESTA_SECCION, TipoMensaje.DANGER);
                    return new ModelAndView("redirect:/menu");
                }
                mensajeErrorDetalle(redirectAttrs, "Opcion Planilla", TipoMensaje.WARNING);
                break;
//                return new ModelAndView("redirect:/vendedor/cia");
            }
            case 11, 12:{
                return new ModelAndView("redirect:/");
            }
        }
        ModelAndView mav = new ModelAndView("redirect:/menu");
        return mav;
    }

    @GetMapping("/chequeo")
    public ModelAndView menuChequeo(
            HttpServletRequest request
    ){
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (cia == null) {
            return new ModelAndView("redirect:/");
        }
        return new ModelAndView("./menu/menu-chequeo");
    }

    @GetMapping("/chequeo/opcion/{opc}")
    public ModelAndView ejecutaMenuChequeo(
            @PathVariable int opc,
            HttpServletRequest request,
            RedirectAttributes redirectAttrs
    ){
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (cia == null) {
            return new ModelAndView("redirect:/");
        }
        Integer idUsuario = (Integer) request.getSession().getAttribute("idUsuario");
        switch (opc){
            case 3:{
                if(!usuarioService.tienePermiso(idUsuario,cia,138)){
                    mensajeErrorDetalle(redirectAttrs, NO_TIENE_PERMISO_PARA_ESTA_SECCION, TipoMensaje.DANGER);
                    return new ModelAndView("redirect:/chequeo");
                }
                return new ModelAndView("redirect:/pedido/pedidos");
            }
        }
        return new ModelAndView("redirect:/chequeo");
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    private static class Credencial {
        String usuario;
        String clave;
    }
}
