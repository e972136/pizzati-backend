package com.pizzati.clientes.controller;


import com.pizzati.clientes.entity.Company;
import com.pizzati.clientes.entity.dao.CompanyResponse;
import com.pizzati.clientes.services.CompanyService;
import com.pizzati.clientes.services.UsuarioService;
import com.pizzati.clientes.utilities.LoggerColor;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("company")
public class CompanyController {

    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));

    private final UsuarioService service;
    private final CompanyService companyService;
    public CompanyController(UsuarioService service, CompanyService companyService) {
        this.service = service;
        this.companyService = companyService;
    }

    @GetMapping(value = "/companies",produces = "application/json")
    List<CompanyResponse> getCompanies(){
        log.infoBlue("getCompanies");
        return service.getCompanies();
    }
    @GetMapping("/getcompany")
    Company getCompany(@RequestParam int cia){
        return companyService.findById(cia);
    }


}
