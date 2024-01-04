package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.Caja;
import com.pizzati.clientes.services.CajaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("caja")
public class CajaController {
    private final CajaService cajaService;

    public CajaController(CajaService cajaService) {
        this.cajaService = cajaService;
    }
    @GetMapping(value = "/getcaja",produces = "application/json")
    List<Caja> getCaja(@RequestParam int idusuario,@RequestParam int cia,@RequestParam int estado){
       if( cajaService.findAllByIdusuarioAndCiaAndEstado(idusuario,cia,estado).isEmpty())
           return new ArrayList<>();
       else
           return cajaService.findAllByIdusuarioAndCiaAndEstado(idusuario,cia,estado);

    }
}
