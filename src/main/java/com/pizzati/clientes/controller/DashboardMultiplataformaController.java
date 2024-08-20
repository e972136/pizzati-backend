package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.vistas.VistaDashboardMultiplataforma;
import com.pizzati.clientes.services.VistaDashboardMultiplataformaService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
@CrossOrigin
@RestController
@RequestMapping("/dashboardmultiplataforma")
public class DashboardMultiplataformaController {
    private final VistaDashboardMultiplataformaService vistaDashboardMultiplataformaService;

    public DashboardMultiplataformaController(VistaDashboardMultiplataformaService vistaDashboardMultiplataformaService) {
        this.vistaDashboardMultiplataformaService = vistaDashboardMultiplataformaService;
    }
    @GetMapping("/inicio")
    List<VistaDashboardMultiplataforma> getInicio(@RequestParam int x){
        System.err.println("entro: "+ LocalDateTime.now());
        return vistaDashboardMultiplataformaService.findAllByCia(x);
    }
}
