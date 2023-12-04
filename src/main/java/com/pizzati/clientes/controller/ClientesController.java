package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.CatalogoClientes;
import com.pizzati.clientes.entity.dao.ClientesRequest;
import com.pizzati.clientes.entity.dao.ClientesResponse;
import com.pizzati.clientes.entity.vistas.VistaClientesSaldo;
import com.pizzati.clientes.repository.CatalogoClientesRepository;
import com.pizzati.clientes.services.ClientesService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class ClientesController {
    private final ClientesService clientesservice;

    public ClientesController(ClientesService clientesservice) {
        this.clientesservice = clientesservice;
    }


//    @GetMapping("/clientes")
//    public String inicio(
//    )
//    {
//        return "principal";
//    }
//    @GetMapping("/clientes/{cia}")
//    public String listarClientes(
//            @PathVariable int cia,
//            @PageableDefault(size = 10,sort = "nombre",direction = Sort.Direction.ASC) Pageable page,
//            Model model
//    ){
//        Page<ClientesResponse> allByCia = clientesservice.findAllByCia(cia,page);
//        model.addAttribute("clientes",allByCia);
//        model.addAttribute("cia",cia);
//        return "clientes";
//    }
//    @GetMapping("/clientes/crear/{cia}")
//    public String crearClienteFormulario(Model modelo,@PathVariable Integer cia){
//        System.err.println(cia);
//        ClientesRequest cliente=new ClientesRequest();
//     cliente.setCia(cia);
//        modelo.addAttribute("cliente",cliente);
//
//        return "clientesCrear";
//    }
//
//
//    @PostMapping("/clientes/crear")
//    public String crearClienteAccion(@ModelAttribute("cliente") ClientesRequest cliente,@ModelAttribute("cia") Integer cia){
//
//        System.err.println("entró");
//        cliente.setCia(cia);
//        clientesservice.saveClientes(cliente);
//        return "redirect:/clientes/"+cia;
//    }
//    @GetMapping("/clientes/editar/{id}")
//    public String editarClienteFormulario(@PathVariable Long id, Model modelo){
//
//        modelo.addAttribute("cliente", clientesservice.findById(id));
//
//        return "clientesEditar";
//    }
//
//    @PostMapping("/clientes/editar/{id}")
//    public String editarClienteAccion(@PathVariable Long id,@ModelAttribute("cliente") ClientesRequest cliente){
//        System.out.println(cliente);
//        System.out.println(id);
//        clientesservice.updateClientes(id,cliente);
//        return "redirect:/clientes/"+cliente.getCia();
//    }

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

}
