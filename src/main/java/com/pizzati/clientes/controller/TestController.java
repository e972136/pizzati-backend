package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.Factura;
import com.pizzati.clientes.entity.FacturaDetalle;
import com.pizzati.clientes.entity.Kardex;
import com.pizzati.clientes.entity.dao.FacturaResponse;
import com.pizzati.clientes.repository.KardexRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
public class TestController {

    private final KardexRepository repository;

    public TestController(KardexRepository repository) {
        this.repository = repository;
    }


    @GetMapping(value = "/kardex")
    public List<Kardex> obtener(
            @RequestParam long id
    ){
        return repository.findAll();
    }
}
