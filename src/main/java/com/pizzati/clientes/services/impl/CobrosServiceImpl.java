package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.services.CobrosService;
import net.sf.jasperreports.engine.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import javax.sql.DataSource;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

@Service
public class CobrosServiceImpl implements CobrosService {
    @Autowired
    private DataSource dataSource;
    @Override
    public byte[] generateReport(String fi, String ff, int idvendedor) throws JRException, IOException, SQLException {

        File file = ResourceUtils.getFile("classpath:reportedecobros.jrxml");
        Map<String,Object> p=new HashMap<>();
        p.put("fi", ""+fi);
        p.put("ff", ""+ff);
        p.put("idvendedor", idvendedor);
        System.err.println(p);
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, p, dataSource.getConnection());
        return JasperExportManager.exportReportToPdf(jasperPrint);
    }
}
