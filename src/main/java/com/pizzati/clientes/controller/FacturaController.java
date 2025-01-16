package com.pizzati.clientes.controller;

import com.pizzati.clientes.entity.dao.FacturaResponse;
import com.pizzati.clientes.entity.vistas.VistaEstadoFactura;
import com.pizzati.clientes.entity.vistas.VistaFacturasPendientes;
import com.pizzati.clientes.entity.vistas.VistaRecibos;
import com.pizzati.clientes.services.FacturaService;
import com.pizzati.clientes.services.VistaEstadoFacturaService;
import com.pizzati.clientes.services.VistaReciboService;
import net.sf.jasperreports.engine.JRException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.core.io.InputStreamResource;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/factura")
public class FacturaController {
    private final FacturaService facturaService;
    private final VistaEstadoFacturaService vistaEstadoFacturaService;
    private final VistaReciboService vistaReciboService;

    public FacturaController(FacturaService facturaService, VistaEstadoFacturaService vistaEstadoFacturaService, VistaReciboService vistaReciboService) {
        this.facturaService = facturaService;
        this.vistaEstadoFacturaService = vistaEstadoFacturaService;
        this.vistaReciboService = vistaReciboService;
    }

    @GetMapping(value = "/factruas_por_cliente",produces = "application/json")
    List<FacturaResponse> facturasPorCliente(
            @RequestParam Long idCliente
    ){
        return facturaService.findAllByIdClienteOrderByFechafacturaDesc(idCliente).stream().filter(facturaResponse -> facturaResponse.getEstado()!=0).toList();
    }
    @GetMapping("/facturaspendientes")
    List<VistaFacturasPendientes> facturaspendientes(@RequestParam int idcliente){
        return facturaService.findAllByIdcliente(idcliente);
    }
    @GetMapping("/facturasrecibo")
    List<VistaRecibos> facturasrecibo(@RequestParam int cia,@RequestParam int idfactura){
        return vistaReciboService.findAllByCiaAndIdfactura(cia,idfactura);
    }

    @Value("${report.path}")
    private String reportPath;

    @GetMapping("/original/{idFactura}/{cia}")
    public ResponseEntity<InputStreamResource> imprimirOriginal(
            @PathVariable long idFactura,
            @PathVariable int cia
    )throws JRException, SQLException, IOException {
        facturaService.exportReport("pdf",idFactura,cia);

        String filename = "factura.pdf";
        String filePath = reportPath + filename;
        File file = new File(filePath);
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=" + filename);

        InputStreamResource resource = new InputStreamResource(new FileInputStream(file));

        return ResponseEntity.ok()
                .headers(headers)
                .contentLength(file.length())
                .contentType(MediaType.parseMediaType("application/pdf"))
                .body(resource);
    }
    @GetMapping("facturacomprobante")
    public List<VistaEstadoFactura> FacturaComprobante(){
        return vistaEstadoFacturaService.findAllByOrderByFechaDesc();
    }
}
