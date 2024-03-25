package com.pizzati.clientes.controller;


import com.pizzati.clientes.entity.Usuario;
import com.pizzati.clientes.entity.dao.LoginResponse;
import com.pizzati.clientes.entity.dao.UsuarioRequest;
import com.pizzati.clientes.repository.UsuarioRepository;
import com.pizzati.clientes.services.UsuarioService;
import groovy.transform.AutoFinal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {
    private final UsuarioService service;
    public UsuarioController(UsuarioService service) {
        this.service = service;
    }
    @GetMapping("/login")
    public ResponseEntity<LoginResponse> validar(
            @RequestParam("user") String user,
            @RequestParam("password") String password,
            @RequestParam("cia") int cia
    ){
        System.out.println("hola");
        int x=service.validacion_usuario(user,password,cia);
        int id_usuario=0;
        if(x!=0){
            id_usuario=service.getIdUserByCia(user,cia);
        }
        System.err.println(x);

        return ResponseEntity.ok(LoginResponse.of(x,id_usuario,0));
    }

    @GetMapping("/obtener")
    public ResponseEntity<LoginResponse> obtener(
            @RequestParam("idusuario") int idusuario,
            @RequestParam("cia") int cia
    ){
        return ResponseEntity.ok(LoginResponse.of(1,idusuario,1));
    }

}
