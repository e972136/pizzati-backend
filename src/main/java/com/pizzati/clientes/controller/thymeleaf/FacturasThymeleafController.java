package com.pizzati.clientes.controller.thymeleaf;

import com.pizzati.clientes.entity.dao.FacturaListado;
import com.pizzati.clientes.services.FacturaService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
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
        mav.addObject("facturas",list);
        return mav;
    }
}
