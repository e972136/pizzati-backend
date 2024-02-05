package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.dao.ChequeResponse;
import com.pizzati.clientes.services.ChequeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("cheque")
public class ChequeController {

    private final ChequeService chequeService;

    public ChequeController(ChequeService chequeService) {
        this.chequeService = chequeService;
    }

    @GetMapping("/{cia}")
    public List<ChequeResponse> getCheques(
            @PathVariable int cia,
            @RequestParam(required = false,defaultValue = "0") int cuenta
    ){
        return chequeService.findCheques(cia,cuenta);
    }


}
