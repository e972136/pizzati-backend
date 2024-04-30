package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.FacturasPorVencer;
import com.pizzati.clientes.repository.CompanyRepository;
import com.pizzati.clientes.repository.FacturasPorVencerRepository;
import com.pizzati.clientes.services.FacturasPorVencerService;
import com.pizzati.clientes.utilities.LoggerColor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;
import org.slf4j.LoggerFactory;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Service
public class FacturasPorVencerServiceImpl implements FacturasPorVencerService {
    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));
    private final CompanyRepository companyRepository;
    private final FacturasPorVencerRepository facturasPorVencerRepository ;

    @Value("${report.path}")
    private String reportPath;

    public FacturasPorVencerServiceImpl(CompanyRepository companyRepository, FacturasPorVencerRepository facturasPorVencerRepository) {
        this.companyRepository = companyRepository;
        this.facturasPorVencerRepository = facturasPorVencerRepository;
    }

    @Override
    public String exportReport(String reportFormat, int cia, int idvendedor) throws FileNotFoundException, JRException {
        List<FacturasPorVencer> facturasPorVencer = facturasPorVencerRepository.FacturasPorVencer(cia,idvendedor);

//        String path="C:\\Users\\Administrador.WIN-UGPU9LCOMH3\\Desktop\\reportes";
        String path=reportPath;
        File file = ResourceUtils.getFile("classpath:facturasxvencer.jrxml");
        JasperReport jr= JasperCompileManager.compileReport(file.getAbsolutePath());
        JRBeanCollectionDataSource ds= new JRBeanCollectionDataSource(facturasPorVencer);
        Map<String,Object> p=new HashMap<>();
        byte[] logo =companyRepository.findById(cia).get().getImg();
        p.put("img", new ByteArrayInputStream(logo));
        p.put("company", companyRepository.findById(cia).get().getCompany());
        log.infoGreen(p+"");
        JasperPrint jasperPrint= JasperFillManager.fillReport(jr, p,ds);
        if(reportFormat.equalsIgnoreCase("html")){
            JasperExportManager.exportReportToHtmlFile(jasperPrint,path+"facturasxvencer.html");
        }
        if(reportFormat.equalsIgnoreCase("pdf")){
            JasperExportManager.exportReportToPdfFile(jasperPrint,path+"facturasxvencer.pdf");
        }


        return "report generated in path:"+path;
    }
}
