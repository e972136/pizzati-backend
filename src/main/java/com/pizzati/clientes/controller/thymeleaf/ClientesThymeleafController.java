package com.pizzati.clientes.controller.thymeleaf;

import com.pizzati.clientes.entity.dao.ClientesRequest;
import com.pizzati.clientes.entity.dao.ClientesResponse;
import com.pizzati.clientes.services.ClientesService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.ui.Model;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/cliente")
public class ClientesThymeleafController {

    private final ClientesService clientesservice;

    public ClientesThymeleafController(ClientesService clientesservice) {
        this.clientesservice = clientesservice;
    }


    @GetMapping()
    public ModelAndView inicio(
    )
    {
        ModelAndView mav = new ModelAndView("./cliente/principal");
        return mav;
    }

    @GetMapping("/cia/{cia}")
    public ModelAndView listarClientes(
            @PathVariable int cia,
            @PageableDefault(size = 10,sort = "nombre",direction = Sort.Direction.ASC) Pageable page
//            ,Model model
    ){
        ModelAndView mav = new ModelAndView("./cliente/clientes-list");


        Page<ClientesResponse> allByCia = clientesservice.findAllByCia(cia,page);
//        model.addAttribute("clientes",allByCia);
//        model.addAttribute("cia",cia);
        mav.addObject("clientes",allByCia);
        mav.addObject("cia",cia);
        return mav;
    }

    @GetMapping("/editar/{id}")
    public ModelAndView editarClienteFormulario(@PathVariable Long id
//            , Model modelo
    ){
        ModelAndView mav = new ModelAndView("./cliente/clientesEditar");
        mav.addObject("cliente",clientesservice.findById(id).orElse(null));
//        modelo.addAttribute("cliente", clientesservice.findById(id).orElse(null));
        return mav;
    }

//    @PostMapping("/editar/{id}")
//    public String editarClienteAccion(@PathVariable Long id,@ModelAttribute("cliente") ClientesRequest cliente){
//        System.out.println(cliente);
//        System.out.println(id);
//        clientesservice.updateClientes(id,cliente);
//        return "redirect:/"+cliente.getCia();
//    }


//    @GetMapping("/crear/{cia}")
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
//    @PostMapping("/crear")
//    public String crearClienteAccion(@ModelAttribute("cliente") ClientesRequest cliente,@ModelAttribute("cia") Integer cia){
//
//        System.err.println("entró");
//        cliente.setCia(cia);
//        clientesservice.saveClientes(cliente);
//        return "redirect:/"+cia;
//    }

}
