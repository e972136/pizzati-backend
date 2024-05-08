package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.dao.ClientesReq;
import com.pizzati.clientes.entity.dao.ClientesResponse;
import com.pizzati.clientes.entity.vistas.VistaClientesSaldo;
import com.pizzati.clientes.services.ClientesService;

import com.pizzati.clientes.utilities.GuardarPedidoObject;
import com.pizzati.clientes.utilities.Para_retrofit;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class ClientesController {
    private final ClientesService clientesservice;

    public ClientesController(ClientesService clientesservice) {
        this.clientesservice = clientesservice;
    }


    @GetMapping(value = "/clientes/bcliente",produces = "application/json")
    public Optional<ClientesResponse> buscarcliente(@RequestParam("id") Long id){

        return clientesservice.findById(id);
    }

    @GetMapping(value = "/clientes/listaclientes",produces = "application/json")
    public List<ClientesResponse> listaclientes(@RequestParam("cia") int cia){
        return clientesservice.findAllByCia(cia);
    }

    @GetMapping(value = "/clientes/clientes_saldo", produces = "application/json")
    public List<VistaClientesSaldo> clientesSaldo(
            @RequestParam("cia") int cia
    ){
        return clientesservice.findAllByCiaOrderByNombre(cia);
    }
    @PostMapping("/clientes/guardar")
    public Integer guardarCliente(@RequestBody ClientesReq clientesReq) {
        return clientesservice.saveCliente(clientesReq);
    }

}
