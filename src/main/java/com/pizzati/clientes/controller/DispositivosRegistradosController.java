package com.pizzati.clientes.controller;

import com.pizzati.clientes.services.DispositivosRegistradosService;
import com.pizzati.clientes.utilities.LoggerColor;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/app")
public class DispositivosRegistradosController {
    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));
    private final DispositivosRegistradosService service;

    public DispositivosRegistradosController(DispositivosRegistradosService service) {
        this.service = service;
    }

    @GetMapping("/login")
    public int validar(
            @RequestParam("dispositivo") String dispositivo

    ){
        log.infoBlue("verificado: "+dispositivo+"->"+service.verificar(dispositivo));
        return service.verificar(dispositivo);
    }
}
