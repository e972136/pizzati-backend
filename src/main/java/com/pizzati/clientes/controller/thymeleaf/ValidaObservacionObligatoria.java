package com.pizzati.clientes.controller.thymeleaf;

import com.pizzati.clientes.entity.DescripcionesObligatorias;
import com.pizzati.clientes.entity.dao.ProductoSolicitudTh;
import com.pizzati.clientes.services.DescripcionesObligatoriasService;
import com.pizzati.clientes.utilities.TipoMensaje;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.pizzati.clientes.utilities.MetodosGeneralesWeb.mensajeErrorDetalle;

public interface ValidaObservacionObligatoria {
    default ModelAndView validar(ProductoSolicitudTh detalle,
                         ModelAndView mav,
                         RedirectAttributes redirectAttrs,
                         ArrayList<ProductoSolicitudTh> carrito,
                         DescripcionesObligatoriasService descripcionesObligatoriasService
    ){
        if(detalle.observacionObligatoria()){
            String[] split = detalle.obs().split(",");
            Set<String> codigos;

            try{
                codigos = Set.of(split);
            }catch (Exception e){
                mensajeErrorDetalle(mav, redirectAttrs, "Debe ingresar los codigos sin repetir de cada producto, separados por coma cuando la cantidad es mayor a 1", TipoMensaje.WARNING, detalle);
                return mav;
            }

//            * valida que no este dentro del mismo carrito *
            for (ProductoSolicitudTh car: carrito){
                if(car.observacionObligatoria()){
                    for(String act:codigos){
                        if(car.obs().toUpperCase().contains(act.toUpperCase())){
                            mensajeErrorDetalle(mav, redirectAttrs, "Codigo de bateria ya se encuentra en la lista! ("+act.toUpperCase()+")", TipoMensaje.WARNING, detalle);
                            return mav;
                        }
                    }
                }
            }

            if(detalle.cantidad()!=codigos.size()){
                mensajeErrorDetalle(mav, redirectAttrs, "Debe ingresar los codigos de cada producto, separados por coma cuando la cantidad es mayor a 1", TipoMensaje.WARNING, detalle);
                return mav;
            }

            List<DescripcionesObligatorias> yaVendidos = descripcionesObligatoriasService.productosVendidos(codigos);
            if(yaVendidos.isEmpty()){
                return null;
            }
            String vendidos = yaVendidos.stream()
                    .map(DescripcionesObligatorias::getCodigoProducto)
                    .collect(Collectors.joining(", "));
            mensajeErrorDetalle(mav, redirectAttrs, "Algunos Codigos ya han sido utilizado anteriormente ("+vendidos+")", TipoMensaje.WARNING, detalle);
            return mav;
        }
        return null;
    }
}
