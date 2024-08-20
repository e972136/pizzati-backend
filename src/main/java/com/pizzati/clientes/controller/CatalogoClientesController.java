package com.pizzati.clientes.controller;

import com.pizzati.clientes.services.*;
import com.pizzati.clientes.utilities.LoggerColor;
import net.sf.jasperreports.engine.JRException;
import org.slf4j.LoggerFactory;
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
import java.util.Calendar;

@RestController

public class CatalogoClientesController {
    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));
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
        log.infoBlue("format:"+format+" cia:"+cia);
        catalogoClientesService.exportReport(format,cia);
        String filename = "clientes."+format;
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
        log.infoBlue("format:"+format+" cia:"+cia+" vendedor:"+idvendedor+" fi:"+fi+" ff:"+ff+" gi:"+gi+" gf:"+gf);
        idvendedor=usuarioService.getIdVendedor(idvendedor).getVendedorid();
        reporteDeVentasService.exportReport(format,cia,idvendedor,fi,ff,gi,gf);
        String filename = "ventas."+format;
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
        log.infoGreen(reportPath);
        cobrosService.generateOrder(pedido,us,cia) ;
        String filename = "orden.pdf";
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
    @GetMapping("reportes/clientescompras/{anio}/{com}/{us}")
    public ResponseEntity<FileSystemResource> generateClientesComprasVendedor(@PathVariable String anio, @PathVariable int com, @PathVariable int us) throws JRException, SQLException, IOException {
        log.infoGreen(reportPath);
        us=usuarioService.getIdVendedor(us).getVendedorid();
        Calendar cal= Calendar.getInstance();
        int year= cal.get(Calendar.YEAR);
        cobrosService.generateComprasClienteVendedor(""+year,com,us) ;
        String filename = "clientes_compras.pdf";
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
    @GetMapping("reportes/catalogopreciossoloexistencia/{cia}/{us}")
    public ResponseEntity<FileSystemResource> generateReportOfPrices(@PathVariable int cia, @PathVariable int us) throws JRException, SQLException, IOException {
        log.infoGreen(reportPath);
        us=usuarioService.getIdVendedor(us).getVendedorid();

        cobrosService.generateReportOfPrices(cia,us) ;
        String filename = "catalogoprecios_soloexistencias.pdf";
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


    @GetMapping("reportes/catalogopreciossoloexistenciasinagrupar/{cia}/{us}")
    public ResponseEntity<FileSystemResource> generateReportOfPrices_NoAgrupate(@PathVariable int cia, @PathVariable int us) throws JRException, SQLException, IOException {
        log.infoGreen(reportPath);
        us=usuarioService.getIdVendedor(us).getVendedorid();

        cobrosService.generateReportOfPricesNoAgrupate(cia,us) ;
        String filename = "catalogoprecios_soloexistencias_sin_agrupar.pdf";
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
    @GetMapping("reportes/transacciones_cliente/{company}/{idcliente}/{usuario}")
    public ResponseEntity<FileSystemResource> generateTransactionClient(@PathVariable int company, @PathVariable int idcliente, @PathVariable int usuario) throws JRException, SQLException, IOException {
        log.infoGreen(reportPath);
        usuario=usuarioService.getIdVendedor(usuario).getVendedorid();
        cobrosService.generateTransactionClient(company,idcliente,usuario) ;
        String filename = "transacciones_cliente.pdf";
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
