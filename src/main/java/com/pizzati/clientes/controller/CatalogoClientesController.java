package com.pizzati.clientes.controller;

import com.pizzati.clientes.repository.CatalogoClientesRepository;
import com.pizzati.clientes.services.CatalogoClientesService;
import net.sf.jasperreports.engine.JRException;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.FileNotFoundException;

@RestController

public class CatalogoClientesController {
    private final CatalogoClientesService catalogoClientesService;

    public CatalogoClientesController(CatalogoClientesService catalogoClientesService) {

        this.catalogoClientesService = catalogoClientesService;
    }

    @GetMapping("clientes/catalogoclientes/{format}/{cia}")
    public ResponseEntity<FileSystemResource> catalogoClientes(@PathVariable String format, @PathVariable int cia) throws JRException, FileNotFoundException {
        System.err.println("format:"+format+" cia:"+cia);
         catalogoClientesService.exportReport(format,cia);
        String filename = "clientes."+format;

        // Replace "/path/to/your/report/directory/" with the actual path
        String filePath = "C:\\Users\\Usuario\\Desktop\\reportes\\" + filename;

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
