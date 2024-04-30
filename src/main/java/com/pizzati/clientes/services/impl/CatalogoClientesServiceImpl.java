package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.CatalogoClientes;
import com.pizzati.clientes.repository.CatalogoClientesRepository;
import com.pizzati.clientes.repository.CompanyRepository;
import com.pizzati.clientes.services.CatalogoClientesService;
import com.pizzati.clientes.utilities.LoggerColor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Service
public class CatalogoClientesServiceImpl implements CatalogoClientesService {
    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));
    private final CatalogoClientesRepository catalogoClientesRepository;
    private final CompanyRepository companyRepository;


    public CatalogoClientesServiceImpl(CatalogoClientesRepository catalogoClientesRepository, CompanyRepository companyRepository) {
        this.catalogoClientesRepository = catalogoClientesRepository;
        this.companyRepository = companyRepository;
    }

    @Override
    public String exportReport(String reportFormat,int cia) throws FileNotFoundException, JRException {


        List<CatalogoClientes> catalogoClientes = catalogoClientesRepository.catalogoCliente(cia);

        String path="C:\\Users\\Usuario\\Desktop\\reportes";
        File file = ResourceUtils.getFile("classpath:catalogoclientes.jrxml");
        JasperReport jr= JasperCompileManager.compileReport(file.getAbsolutePath());
        JRBeanCollectionDataSource ds= new JRBeanCollectionDataSource(catalogoClientes);
        Map<String,Object> p=new HashMap<>();
        byte[] logo =companyRepository.findById(cia).get().getImg();
        p.put("img", new ByteArrayInputStream(logo));
        log.infoGreen(p+"");
        JasperPrint jasperPrint= JasperFillManager.fillReport(jr, p, ds);
        if(reportFormat.equalsIgnoreCase("html")){
            JasperExportManager.exportReportToHtmlFile(jasperPrint,path+"\\clientes.html");
        }
        if(reportFormat.equalsIgnoreCase("pdf")){
            JasperExportManager.exportReportToPdfFile(jasperPrint,path+"\\clientes.pdf");
        }


        return "report generated in path:"+path;
    }
}
