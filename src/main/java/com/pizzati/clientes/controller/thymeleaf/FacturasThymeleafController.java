package com.pizzati.clientes.controller.thymeleaf;

import com.pizzati.clientes.entity.Factura;
import com.pizzati.clientes.entity.FacturaDetalle;
import com.pizzati.clientes.entity.dao.FacturaDetalleResponse;
import com.pizzati.clientes.entity.dao.FacturaListado;
import com.pizzati.clientes.services.FacturaService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
@RequestMapping("/factura")
public class FacturasThymeleafController {
    private final FacturaService facturaService;

    public FacturasThymeleafController(FacturaService facturaService) {
        this.facturaService = facturaService;
    }

    @GetMapping()
    public String menuFacturas(){
        return "facturas-principal";
    }


    @GetMapping("/cia/{cia}")
    public ModelAndView getAllFacturasPorCia(
            @PathVariable int cia
    ){
        ModelAndView mav = new ModelAndView("facturas-list");
        List<FacturaListado> list = facturaService.findAllForSales(cia).stream().map(FacturaListado::fromEntity).toList();
        mav.addObject("cia",cia);
        mav.addObject("facturas",list);
        return mav;
    }

    @GetMapping("/crearFactura/{cia}")
    public ModelAndView addFactura(
            @PathVariable int cia
    ){
        ModelAndView mav = new ModelAndView("facturas-crear");
        FacturaListado factura = new FacturaListado();
        mav.addObject("cia",cia);
        mav.addObject("factura",factura);
        return mav;
    }

//    verFactura(id=${factura.id}
    @GetMapping("/verFactura")
    public ModelAndView verFactura(
            @RequestParam long id
    ){
        ModelAndView mav = new ModelAndView("facturas-ver");
        FacturaListado factura = FacturaListado.fromEntity(facturaService.findFacturaId(id));
        List<FacturaDetalleResponse> facturaDetalle = facturaService.findDetalleFactura(id);
        mav.addObject("cia",factura.getCia());
        mav.addObject("factura",factura);
        mav.addObject("facturaDetalle",facturaDetalle);
        return mav;
    }
}
