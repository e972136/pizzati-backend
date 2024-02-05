package com.pizzati.clientes.controller;

import com.pizzati.clientes.services.AppRecibosService;
import com.pizzati.clientes.utilities.GuardarPedidoObject;
import com.pizzati.clientes.utilities.GuardarReciboObject;
import com.pizzati.clientes.utilities.Para_retrofit;
import com.pizzati.clientes.utilities.ReciboRetrofit;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("apprecibo")
public class AppReciboController {
    private final AppRecibosService appRecibosService;

    public AppReciboController(AppRecibosService appRecibosService) {
        this.appRecibosService = appRecibosService;
    }

    @PostMapping("/guardarrecibo")
    public GuardarReciboObject guardarRecibo(@RequestBody ReciboRetrofit reciboRetrofit) {
        return appRecibosService.procesar(reciboRetrofit);
    }
}
