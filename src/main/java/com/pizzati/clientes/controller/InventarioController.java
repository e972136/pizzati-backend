package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.dao.AjusteEntradaInventarioDAO;
import com.pizzati.clientes.entity.dao.AjusteEntradaInventarioRequest;
import com.pizzati.clientes.services.InventarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventario")
public class InventarioController {

    private final InventarioService inventarioService;

    public InventarioController(InventarioService inventarioService) {
        this.inventarioService = inventarioService;
    }


    @GetMapping("/obtener-ajustes-inventario")
    public ResponseEntity<List<AjusteEntradaInventarioDAO>> consultaAjusteEntradaInventario(
            @RequestParam(required = false,defaultValue = "0") Integer tipoAjuste
    ){
        return ResponseEntity.ok(inventarioService.findAllajusteEntradaInventario(tipoAjuste));
    }

    @PostMapping("/almancenar-ajuste-inventario")
    public ResponseEntity<AjusteEntradaInventarioDAO> almacenarAjusteEntradaInventario(
            @RequestBody AjusteEntradaInventarioRequest ajusteEntradaInventarioRequest
    ){
        return ResponseEntity.ok(inventarioService.setAjusteEntradaInventario(ajusteEntradaInventarioRequest));
    }
}
