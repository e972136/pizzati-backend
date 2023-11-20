package com.pizzati.clientes.controller;


import com.pizzati.clientes.entity.Usuario;
import com.pizzati.clientes.entity.dao.CompanyResponse;
import com.pizzati.clientes.services.UsuarioService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("company")
public class CompanyController {

    private final UsuarioService service;

    public CompanyController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping(value = "/companies",produces = "application/json")
    List<CompanyResponse> getCompanies(){
        System.out.println("getCompanies");
        return service.getCompanies();
    }


}
