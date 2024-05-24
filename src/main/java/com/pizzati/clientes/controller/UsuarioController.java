package com.pizzati.clientes.controller;


import com.pizzati.clientes.entity.dao.LoginResponse;
import com.pizzati.clientes.services.UsuarioService;
import com.pizzati.clientes.utilities.LoggerColor;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/usuario")
public class UsuarioController {
    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));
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
        log.infoGreen("Hola "+user);
        int x=service.validacion_usuario(user,password,cia);
        int idUsuario=0;
        if(x!=0){
            idUsuario=service.getIdUserByCia(user,cia);
        }
        log.infoBlue("usuario "+user+": "+x);

        return ResponseEntity.ok(LoginResponse.of(x,idUsuario,0));
    }

    @GetMapping("/obtener")
    public ResponseEntity<LoginResponse> obtener(
            @RequestParam("idusuario") int idusuario,
            @RequestParam("cia") int cia
    ){
        return ResponseEntity.ok(LoginResponse.of(1,idusuario,1));
    }

    @GetMapping("/permiso")
    public ResponseEntity<Boolean> tienePermiso(
            @RequestParam("idUsuario") int idUsuario,
            @RequestParam("cia") int cia,
            @RequestParam("perm") int perm
    ){
        log.infoGreen("usuario/permiso");
        return ResponseEntity.ok(service.tienePermiso(idUsuario,cia,perm));
    }
}
