package com.pizzati.clientes.controller;

import com.pizzati.clientes.services.*;
import net.sf.jasperreports.engine.JRException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;

@RestController

public class CatalogoClientesController {
    private final CatalogoClientesService catalogoClientesService;
    private final ReporteDeVentasService reporteDeVentasService;
    private final UsuarioService usuarioService;
    private final FacturasPorVencerService facturasPorVencerService;
    private final CobrosService cobrosService;
    public CatalogoClientesController(CatalogoClientesService catalogoClientesService, ReporteDeVentasService reporteDeVentasService, UsuarioService usuarioService, FacturasPorVencerService facturasPorVencerService, CobrosService cobrosService) {

        this.catalogoClientesService = catalogoClientesService;
        this.reporteDeVentasService = reporteDeVentasService;
        this.usuarioService = usuarioService;
        this.facturasPorVencerService = facturasPorVencerService;
        this.cobrosService = cobrosService;
    }

    @GetMapping("clientes/catalogoclientes/{format}/{cia}")
    public ResponseEntity<FileSystemResource> catalogoClientes(@PathVariable String format, @PathVariable int cia) throws JRException, FileNotFoundException {
        System.err.println("format:"+format+" cia:"+cia);
         catalogoClientesService.exportReport(format,cia);
        String filename = "clientes."+format;

        // Replace "/path/to/your/report/directory/" with the actual path
//        String filePath = "C:\\Users\\Administrador.WIN-UGPU9LCOMH3\\Desktop\\reportes\\" + filename;
        String filePath = reportPath + filename;

        File file = new File(filePath);
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename);
        headers.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_PDF_VALUE);

        return ResponseEntity.ok()
                .headers(headers)
                .contentLength(file.length())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(new FileSystemResource(file));


    }

    @GetMapping("reportes/ventas/{format}/{cia}/{idvendedor}/{fi}/{ff}/{gi}/{gf}")
    public ResponseEntity<FileSystemResource> reporteVentas(@PathVariable String format, @PathVariable int cia, @PathVariable int idvendedor, @PathVariable String fi, @PathVariable String ff, @PathVariable String gi, @PathVariable String gf) throws JRException, FileNotFoundException {
        System.err.println("format:"+format+" cia:"+cia+" vendedor:"+idvendedor+" fi:"+fi+" ff:"+ff+" gi:"+gi+" gf:"+gf);
        idvendedor=usuarioService.getIdVendedor(idvendedor).getVendedorid();
        reporteDeVentasService.exportReport(format,cia,idvendedor,fi,ff,gi,gf);
        String filename = "ventas."+format;


//        String filePath = "C:\\Users\\Administrador.WIN-UGPU9LCOMH3\\Desktop\\reportes\\" + filename;
        String filePath = reportPath + filename;

        File file = new File(filePath);
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename);
        headers.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_PDF_VALUE);

        return ResponseEntity.ok()
                .headers(headers)
                .contentLength(file.length())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(new FileSystemResource(file));


    }
    @GetMapping("reportes/facturasxvencer/{format}/{cia}/{idvendedor}")
    public ResponseEntity<FileSystemResource> facturasxvencer(@PathVariable String format, @PathVariable int cia, @PathVariable int idvendedor) throws JRException, FileNotFoundException {
        idvendedor=usuarioService.getIdVendedor(idvendedor).getVendedorid();
        facturasPorVencerService.exportReport(format,cia,idvendedor);
        String filename = "facturasxvencer."+format;


//        String filePath = "C:\\Users\\Administrador.WIN-UGPU9LCOMH3\\Desktop\\reportes\\" + filename;
        String filePath = reportPath + filename;

        File file = new File(filePath);
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename);
        headers.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_PDF_VALUE);
        return ResponseEntity.ok()
                .headers(headers)
                .contentLength(file.length())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(new FileSystemResource(file));
    }
    @GetMapping("reportes/cobros/{fi}/{ff}/{idvendedor}/{cia}")
    public ResponseEntity<FileSystemResource> generateReport(@PathVariable String fi, @PathVariable String ff, @PathVariable int idvendedor, @PathVariable int cia) throws JRException, SQLException, IOException {

        idvendedor = usuarioService.getIdVendedor(idvendedor).getVendedorid();
        cobrosService.generateReport(fi, ff, idvendedor, cia);
        String filename = "cobros.pdf";
//        String directoryPath = "C:\\Users\\Administrador.WIN-UGPU9LCOMH3\\Desktop\\reportes\\";
        String directoryPath = reportPath;
        String filePath = directoryPath + filename;
        File file = new File(filePath);
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename);
        headers.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_PDF_VALUE);
        return ResponseEntity.ok()
                .headers(headers)
                .contentLength(file.length())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(new FileSystemResource(file));

    }


    @Value("${report.path}")
    private String reportPath;

    @GetMapping("reportes/orden/{pedido}/{us}/{cia}")
    public ResponseEntity<FileSystemResource> generateOrder(@PathVariable int pedido, @PathVariable int us, @PathVariable int cia) throws JRException, SQLException, IOException {
        System.err.println(reportPath);

        cobrosService.generateOrder(pedido,us,cia) ;
        String filename = "orden.pdf";
//        String filePath = "C:\\Users\\Administrador.WIN-UGPU9LCOMH3\\Desktop\\reportes\\" + filename;
        String filePath = reportPath + filename;

        File file = new File(filePath);
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename);
        headers.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_PDF_VALUE);
        return ResponseEntity.ok()
                .headers(headers)
                .contentLength(file.length())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(new FileSystemResource(file));

    }
}
