package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.dao.TablasDAO;
import com.pizzati.clientes.services.TablasService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TablasController {
    private final TablasService tablasService;

    public TablasController(TablasService tablasService) {
        this.tablasService = tablasService;
    }

    @GetMapping(value = "/tablas")
    public List<TablasDAO> obtener(
            @RequestParam String grupo
    ){
        return tablasService.findByGrupo(grupo);
    }
}
