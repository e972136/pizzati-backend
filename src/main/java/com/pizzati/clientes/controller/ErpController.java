package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.Company;
import com.pizzati.clientes.entity.ERP.Objeto1;
import com.pizzati.clientes.entity.ERP.ObjetoPatitoReq;
import com.pizzati.clientes.services.erp.ConsultaService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/erp")
public class ErpController {
    @Value("${spring.datasource.url}")
    private String databaseUrl;

    @Value("${spring.datasource.username}")
    private String username;

    @Value("${spring.datasource.password}")
    private String password;

    private final ConsultaService consultaService;

    public ErpController(ConsultaService consultaService) {

        this.consultaService = consultaService;
    }

    @GetMapping("/database-config")
    public Map<String, String> getDatabaseConfig() {
        Map<String, String> config = new HashMap<>();
        config.put("url", databaseUrl);
        config.put("username", username);
        config.put("password", password);
        System.out.println("hola");
        return config;
    }
    @PostMapping("/ejecutarconsulta")
    String getCompany(@RequestBody ObjetoPatitoReq dato){
        consultaService.ejecutarConsulta(dato.getC());
        return "consulta ejecutada:"+dato;
    }

    @PostMapping("/versiesta")
    boolean versiesta(@RequestBody ObjetoPatitoReq dato){
        return consultaService.versiesta(dato.getC());
    }

    @PostMapping("/llenartabla")
    List<Map<String, Object>> llenartabla(@RequestBody ObjetoPatitoReq dato){
        return consultaService.llenarTabla(dato.getC());

    }
    @PostMapping("/llenararreglo")
    List<String> llenararreglo(@RequestBody ObjetoPatitoReq dato){
        // System.err.println(consultaService.llenarTabla(dato.getC()));
        return consultaService.llenarArreglo(dato.getC());

    }
    @PostMapping("/valor")
    String valor(@RequestBody ObjetoPatitoReq dato){
        return consultaService.valor(dato.getC());
    }


    @GetMapping("/sacarimagen")
    byte[] sacarimagen(@RequestParam int x){
        return consultaService.sacarimagen(x);
    }
    @GetMapping("/sacarimagenfirma")
    byte[] sacarimagenfirma(@RequestParam int x){
        return consultaService.sacarimagenfirma(x);
    }
    @PostMapping("/doble")
    String doble(@RequestBody Objeto1 dato){
        System.err.println("hola");
        return consultaService.doble(dato.getXx(),dato.getXy());
    }





}