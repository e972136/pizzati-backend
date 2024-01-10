package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.Caja;
import com.pizzati.clientes.entity.CajaTransacciones;
import com.pizzati.clientes.services.CajaService;
import com.pizzati.clientes.services.CajaTransaccionesService;
import com.pizzati.clientes.utilities.MetodosGenerales;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("caja")
public class CajaController {
    private final CajaService cajaService;
    private final CajaTransaccionesService cajaTransaccionesService;

    public CajaController(CajaService cajaService, CajaTransaccionesService cajaTransaccionesService) {
        this.cajaService = cajaService;
        this.cajaTransaccionesService = cajaTransaccionesService;
    }
    @GetMapping(value = "/getcaja",produces = "application/json")
    List<Caja> getCaja(@RequestParam int idusuario,@RequestParam int cia,@RequestParam int estado){
       if( cajaService.findAllByIdusuarioAndCiaAndEstado(idusuario,cia,estado).isEmpty())
           return new ArrayList<>();
       else
           return cajaService.findAllByIdusuarioAndCiaAndEstado(idusuario,cia,estado);

    }


    @PostMapping("/abrircaja")
    public int abrirCaja(@RequestBody Caja caja) {
        caja.setFechaapertura(LocalDateTime.now());
        int c= cajaService.abrirCaja(caja);
        cajaTransaccionesService.insertarTransaccion(CajaTransacciones.of(1,0,caja.getValorinicial(),LocalDateTime.now(),"apertura de caja",0,caja.getCia(),c));
        return c;
}
    @PostMapping("/cerrarcaja")
    public String cerrarcaja(@RequestParam int id, @RequestParam BigDecimal valorFinal) {
        Caja caja= cajaService.cerrarCaja(id, valorFinal);
        BigDecimal bigDecimal= caja.getValoractual().negate();
        cajaTransaccionesService.insertarTransaccion(CajaTransacciones.of(1,3,bigDecimal, LocalDateTime.now(),"cierre de caja",1,caja.getCia(),caja.getId()));
        return "Lps."+ MetodosGenerales.cambioFormatoAEstandar(""+caja.getDiferencia()) ;
    }
    @PostMapping("/salidacaja")
    public String salidacaja(@RequestParam BigDecimal monto, @RequestParam String observacion, @RequestParam int cia, @RequestParam int idcaja){
        return cajaTransaccionesService.insertarTransaccion(CajaTransacciones.of(1,2,monto.negate(),LocalDateTime.now(),observacion,0,cia, idcaja));
    }
}
