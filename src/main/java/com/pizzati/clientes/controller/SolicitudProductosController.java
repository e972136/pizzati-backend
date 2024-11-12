package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.SolicitudProductos;
import com.pizzati.clientes.services.SolicitudProductosService;
import com.pizzati.clientes.utilities.GuardarSolicitudObject;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("solicitudproducto")
public class SolicitudProductosController {
    private final SolicitudProductosService solicitudProductosService;
    public SolicitudProductosController(SolicitudProductosService solicitudProductosService) {
        this.solicitudProductosService = solicitudProductosService;
    }
    @PostMapping("/guardarsolicitud")
    public Integer guardarSolicitud(@RequestBody GuardarSolicitudObject guardarSolicitudObject) {
        SolicitudProductos sol=new SolicitudProductos();
        sol.setIdusuario(guardarSolicitudObject.getSolicitudProductosRequest().getIdusuario());
        sol.setIdgira(guardarSolicitudObject.getSolicitudProductosRequest().getIdgira());
        sol.setEstado(1);
        sol.setCia(guardarSolicitudObject.getSolicitudProductosRequest().getCia());
        int x= solicitudProductosService.saveSolicitud(sol,guardarSolicitudObject.getSolicitudProductosDetalleList());
        System.out.println("retorno");
        return x;
    }
}
