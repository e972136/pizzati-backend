package com.pizzati.clientes.controller;

import com.pizzati.clientes.services.DispositivosRegistradosService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/app")
public class DispositivosRegistradosController {
    private final DispositivosRegistradosService service;

    public DispositivosRegistradosController(DispositivosRegistradosService service) {
        this.service = service;
    }

    @GetMapping("/login")
    public int validar(
            @RequestParam("dispositivo") String dispositivo

    ){
        System.out.println("verificado: "+service.verificar(dispositivo));
          return service.verificar(dispositivo);
    }
}
