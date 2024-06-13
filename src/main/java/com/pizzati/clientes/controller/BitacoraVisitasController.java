package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.BitacoraVisitas;
import com.pizzati.clientes.entity.BitacoraVisitasDetalle;
import com.pizzati.clientes.entity.vistas.VistaClientesBitacora;
import com.pizzati.clientes.entity.vistas.VistaVendedorGiraBitacora;
import com.pizzati.clientes.services.BitacoraVisitasService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("bitacoravisitas")
public class BitacoraVisitasController {
    private final BitacoraVisitasService bitacoraVisitasService;

    public BitacoraVisitasController(BitacoraVisitasService bitacoraVisitasService) {
        this.bitacoraVisitasService = bitacoraVisitasService;
    }

    @PostMapping("/guardarbitacoravisitas")//SE UTILIZA CUANDO NO HAY UNA BITACORA ACTIVA, AL PRESIONAR ABRIR
    public int guardarBitacoraVisitas(@RequestBody BitacoraVisitas bitacoraVisitas){
        return bitacoraVisitasService.saveBitacoraVisita(bitacoraVisitas);
    }
    @PostMapping("/guardarbitacoravisitasdetalle")
    public int guardarBitacoraVisitasDetalle(@RequestBody BitacoraVisitasDetalle bitacoraVisitasDetalle){
        return bitacoraVisitasService.saveBitacoraVisitaDetalle(bitacoraVisitasDetalle);
    }
    @GetMapping("/obtenerclientesbitacora")
    public List<VistaClientesBitacora> obtenerClientesBitacora(@RequestParam("idgira") int idgira, @RequestParam("cia") int cia){
        return bitacoraVisitasService.findAllByIdgiraAndCia(idgira,cia);
    }
    @PostMapping("/cambiarbitacoravisitas")
    public int cambiarBitacoraVisitas(@RequestBody BitacoraVisitas bitacoraVisitas, int idgira, int cia){
        return bitacoraVisitasService.cambiarBitacora(bitacoraVisitas,idgira,cia);
    }
    @GetMapping("/obtenerbitacoraactiva")
    public ResponseEntity<Integer> obtenerBitacoraActiva(@RequestParam("idgira") int idgira, @RequestParam("cia") int cia){
        return ResponseEntity.ok(bitacoraVisitasService.obtenerBitacoraActiva(idgira,cia));
    }
    @GetMapping("/obtenervendedorgirabitacora")
    public List<VistaVendedorGiraBitacora> obtenervendedorgirabitacora(@RequestParam("id") int id, @RequestParam("cia") int cia){
        //System.err.println("solicitaron vendedor gira bitacora");
        return bitacoraVisitasService.findAllByIdAndCia(id,cia);
    }

}
