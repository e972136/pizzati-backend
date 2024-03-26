package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.CatalogoClientes;
import com.pizzati.clientes.entity.Reporte_Ventas;
import com.pizzati.clientes.repository.CompanyRepository;
import com.pizzati.clientes.repository.ReporteDeVentasRepository;
import com.pizzati.clientes.services.CatalogoClientesService;
import com.pizzati.clientes.services.ReporteDeVentasService;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReporteDeVentasServiceImpl implements ReporteDeVentasService {
    private final ReporteDeVentasRepository reporteDeVentasRepository;
    private final CompanyRepository companyRepository;


    @Value("${report.path}")
    private String reportPath;

    public ReporteDeVentasServiceImpl(ReporteDeVentasRepository reporteDeVentasRepository, CompanyRepository companyRepository) {
        this.reporteDeVentasRepository = reporteDeVentasRepository;
        this.companyRepository = companyRepository;
    }


    @Override
    public String exportReport(String reportFormat, int cia, int idvendedor, String fi, String ff, String gi, String gf) throws FileNotFoundException, JRException {
        List<Reporte_Ventas> reporte_ventas = reporteDeVentasRepository.ReporteVentas(cia,idvendedor,fi,ff,gi,gf);
//       String path="C:\\Users\\Administrador.WIN-UGPU9LCOMH3\\Desktop\\reportes";
       String path=reportPath;
        File file = ResourceUtils.getFile("classpath:reporte_de_ventas_general_app.jrxml");
        JasperReport jr= JasperCompileManager.compileReport(file.getAbsolutePath());
        JRBeanCollectionDataSource ds= new JRBeanCollectionDataSource(reporte_ventas);
        Map<String,Object> p=new HashMap<>();
        byte[] logo =companyRepository.findById(cia).get().getImg();
        p.put("img", new ByteArrayInputStream(logo));
        p.put("fi", fi);
        p.put("ff", ff);
        p.put("company", companyRepository.findById(cia).get().getCompany());
        System.out.println(p);
        JasperPrint jasperPrint= JasperFillManager.fillReport(jr, p, ds);
        if(reportFormat.equalsIgnoreCase("html")){
            JasperExportManager.exportReportToHtmlFile(jasperPrint,path+"ventas.html");
        }
        if(reportFormat.equalsIgnoreCase("pdf")){
            JasperExportManager.exportReportToPdfFile(jasperPrint,path+"ventas.pdf");
        }


        return "report generated in path:"+path;
    }
}
