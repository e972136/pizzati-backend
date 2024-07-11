package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.dao.ClientesReq;
import com.pizzati.clientes.entity.dao.ClientesResponse;
import com.pizzati.clientes.entity.dao.TablaNichoCliente;
import com.pizzati.clientes.entity.vistas.VistaClientesSaldo;
import com.pizzati.clientes.services.ClientesService;

import com.pizzati.clientes.utilities.ClienteRetrofit;
import com.pizzati.clientes.utilities.LoggerColor;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import com.pizzati.clientes.entity.dao.ConsultaCliente;

@RestController
public class ClientesController {

    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));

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
    public ClienteRetrofit guardarCliente(@RequestBody ClientesReq clientesReq) {
        return clientesservice.saveCliente(clientesReq);
    }

    @GetMapping("/clientes/nichos")
    public List<TablaNichoCliente> traerNichos(
            @RequestParam("id") Long id
    ){
        log.infoGreen("/clientes/nichos");
        return clientesservice.traerNichosCliente(id);
    }
    @PostMapping(value="/clientes/guardarimagen",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String guardarimagen(@RequestParam("idcliente") Long idcliente,@RequestParam("multipart") MultipartFile multipart) throws IOException {
        System.out.println("hola");
        return clientesservice.SubirImagenEstablecimiento(idcliente,multipart);
    }

    @GetMapping("/clientes/obtenerimagen")
    public byte[] obtenerimagen(@RequestParam("idcliente") Long idcliente) throws IOException {
        return clientesservice.ObtenerImagenEstablecimiento(idcliente);
    }


    @GetMapping("/clientes/info_modifica_cliente")
    public ConsultaCliente consultaCliente(
            @RequestParam("idcliente") Long idcliente,
            @RequestParam("cia") int cia
    ){
        System.out.println("aqui");
        return clientesservice.obtenerInfoClientesModifica(idcliente,cia);
    }
}
