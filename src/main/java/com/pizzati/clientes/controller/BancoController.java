package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.dao.BancoResponse;
import com.pizzati.clientes.services.BancoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("banco")
public class BancoController {
    private final BancoService bancoService;

    public BancoController(BancoService bancoService) {
        this.bancoService = bancoService;
    }

    @GetMapping("/getbancos")
    public List<BancoResponse> getBanco(int cia){
        return bancoService.findAllByCia(cia);

    }

}
