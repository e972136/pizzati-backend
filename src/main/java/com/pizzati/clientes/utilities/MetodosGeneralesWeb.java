package com.pizzati.clientes.utilities;

import com.pizzati.clientes.entity.Clientes;
import com.pizzati.clientes.entity.dao.ProductoSolicitudTh;
import com.pizzati.clientes.services.ClientesService;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import static java.util.Objects.isNull;

public class MetodosGeneralesWeb {
    public static void mensajeErrorDetalle(RedirectAttributes redirectAttrs, String mensaje, TipoMensaje tipoMensaje) {
        redirectAttrs
                .addFlashAttribute("mensaje", mensaje)
                .addFlashAttribute("clase", tipoMensaje.getData());
    }


    public static void mensajeErrorDetalle(ModelAndView mav, RedirectAttributes redirectAttrs, String mensaje, TipoMensaje tipoMensaje, ProductoSolicitudTh producto) {
        redirectAttrs
                .addFlashAttribute("mensaje", mensaje)
                .addFlashAttribute("clase", tipoMensaje.getData());


        mav.addObject("codigoProducto", producto.codigoProducto());
        mav.addObject("cantidad", producto.cantidad());
        mav.addObject("precio", producto.precioVendido());
        mav.addObject("obs", producto.obs());
    }

    public static Integer buscarConsumidorFinal(Integer cia, ClientesService clientesService, RedirectAttributes redirectAttrs) {
        Clientes c = clientesService.findFirstByNombreAndCia("CONSUMIDOR FINAL",cia);
        if(isNull(c)){
            mensajeErrorDetalle(redirectAttrs,"No existe cliente CONSUMIDOR FINAL!",TipoMensaje.INFO);
            return null;
        }
        return c.getId().intValue();
    }

}
