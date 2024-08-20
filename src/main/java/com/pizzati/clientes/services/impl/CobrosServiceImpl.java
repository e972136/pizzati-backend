package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.repository.CompanyRepository;
import com.pizzati.clientes.repository.PedidoRepository;
import com.pizzati.clientes.repository.VendedorRepository;
import com.pizzati.clientes.services.CobrosService;
import com.pizzati.clientes.utilities.LoggerColor;
import com.zaxxer.hikari.HikariDataSource;
import com.zaxxer.hikari.HikariPoolMXBean;
import net.sf.jasperreports.engine.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;
import org.slf4j.LoggerFactory;

import javax.sql.DataSource;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Service
public class CobrosServiceImpl implements CobrosService {
    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));
    private final JdbcTemplate jdbcTemplate;
    private DataSource dataSource;
    private final CompanyRepository companyRepository;
    private final PedidoRepository pedidoRepository;
    private final VendedorRepository vendedorRepository;

    public CobrosServiceImpl(JdbcTemplate jdbcTemplate, DataSource dataSource, CompanyRepository companyRepository, PedidoRepository pedidoRepository, VendedorRepository vendedorRepository) {
        this.jdbcTemplate = jdbcTemplate;
        this.dataSource = dataSource;
        this.companyRepository = companyRepository;
        this.pedidoRepository = pedidoRepository;
        this.vendedorRepository = vendedorRepository;
    }

    @Value("${report.path}")
    private String reportPath;

    @Override
    public String generateReport(String fi, String ff, int idvendedor, int cia) throws JRException, IOException, SQLException {
        log.infoGreen(reportPath);
//        String path="C:\\Users\\Administrador.WIN-UGPU9LCOMH3\\Desktop\\reportes";
        String path = reportPath;
        File file = ResourceUtils.getFile("classpath:reportedecobros.jrxml");
        Map<String, Object> p = new HashMap<>();
        p.put("fi", "" + fi);
        p.put("ff", "" + ff);
        p.put("idvendedor", idvendedor);
        byte[] logo = companyRepository.findById(cia).get().getImg();
        p.put("img", new ByteArrayInputStream(logo));
        p.put("company", companyRepository.findById(cia).get().getCompany());
        log.infoBlue("p:" + p);
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        try (Connection connection = dataSource.getConnection()) {
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, p, connection);
            JasperExportManager.exportReportToPdfFile(jasperPrint, path + "cobros.pdf");
            HikariDataSource hikariDataSource = (HikariDataSource) jdbcTemplate.getDataSource();
            HikariPoolMXBean poolMXBean = hikariDataSource.getHikariPoolMXBean();
            int conexionesActivas = poolMXBean.getActiveConnections();
            log.infoRed("conexionesActivas:" + conexionesActivas);
        } catch (Exception e) {
            e.printStackTrace();
            // Manejar la excepción según sea necesario
        }
        return "exito";
    }

    @Override
    public String generateOrder(int pedido, int us, int cia) throws JRException, IOException, SQLException {
        log.infoBlue(reportPath);
        String path = reportPath;
        File file = ResourceUtils.getFile("classpath:orden_pedido_contometro.jrxml");
        Map<String, Object> p = new HashMap<>();
        p.put("pedido", "" + pedido);
        p.put("cia", "" + cia);
        p.put("us", us);
        p.put("company", companyRepository.findById(cia).get().getCompany());
        if (pedidoRepository.findById(pedido).get().getFirma() == null){
            p.put("img", null);
        }
        else{
            p.put("img", new ByteArrayInputStream(pedidoRepository.findById(pedido).get().getFirma()));
        }

        log.infoBlue("p:" + p);
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        try (Connection connection = dataSource.getConnection()) {
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, p, connection);
            JasperExportManager.exportReportToPdfFile(jasperPrint, path + "orden.pdf");
            HikariDataSource hikariDataSource = (HikariDataSource) jdbcTemplate.getDataSource();
            HikariPoolMXBean poolMXBean = hikariDataSource.getHikariPoolMXBean();
            int conexionesActivas = poolMXBean.getActiveConnections();
            log.infoRed("conexionesActivas:" + conexionesActivas);
        } catch (Exception e) {
            e.printStackTrace();
            // Manejar la excepción según sea necesario
        }
        return "exito";
    }
    public String generateOrder1(int pedido, int us, int cia) throws JRException, IOException, SQLException {
        log.infoBlue(reportPath);
        String path = reportPath;
        File file = ResourceUtils.getFile("classpath:orden_pedido_contometro1.jrxml");
        Map<String, Object> p = new HashMap<>();
        p.put("pedido", "" + pedido);
        p.put("cia", "" + cia);
        p.put("us", us);
        p.put("company", companyRepository.findById(cia).get().getCompany());
        if (pedidoRepository.findById(pedido).get().getFirma() == null){
            p.put("img", null);
        }
        else{
            p.put("img", new ByteArrayInputStream(pedidoRepository.findById(pedido).get().getFirma()));
        }
        log.infoBlue("p:" + p);
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        try (Connection connection = dataSource.getConnection()) {
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, p, connection);
            JasperExportManager.exportReportToPdfFile(jasperPrint, path + "orden.pdf");
            HikariDataSource hikariDataSource = (HikariDataSource) jdbcTemplate.getDataSource();
            HikariPoolMXBean poolMXBean = hikariDataSource.getHikariPoolMXBean();
            int conexionesActivas = poolMXBean.getActiveConnections();
            log.infoRed("conexionesActivas:" + conexionesActivas);
        } catch (Exception e) {
            e.printStackTrace();
            // Manejar la excepción según sea necesario
        }
        return "exito";
    }

    @Override
    public String generateComprasClienteVendedor(String anio, int com, int us) throws FileNotFoundException, JRException {
        log.infoBlue(reportPath);
        String path = reportPath;
        File file = ResourceUtils.getFile("classpath:clientes_compras_saldo_xgira_vendedores.jrxml");
        Map<String, Object> p = new HashMap<>();
        p.put("anio", "" + anio);
        p.put("estado1", "" + 1);
        p.put("estado2", "" + 1);
        p.put("gira", "" + us);
        p.put("hgira", "" + us);
        byte[] logo = companyRepository.findById(com).get().getImg();
        p.put("img", new ByteArrayInputStream(logo));
        p.put("user", vendedorRepository.findById(us).get().getNombreVendedor());
        p.put("com", com);
        log.infoBlue("p:" + p);
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        try (Connection connection = dataSource.getConnection()) {
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, p, connection);
            JasperExportManager.exportReportToPdfFile(jasperPrint, path + "clientes_compras.pdf");
            HikariDataSource hikariDataSource = (HikariDataSource) jdbcTemplate.getDataSource();
            HikariPoolMXBean poolMXBean = hikariDataSource.getHikariPoolMXBean();
            int conexionesActivas = poolMXBean.getActiveConnections();
            log.infoRed("conexionesActivas:" + conexionesActivas);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "exito";
    }
    @Override
    public String generateReportOfPrices(int cia,int us) throws FileNotFoundException, JRException{
        log.infoBlue(reportPath);
        String path = reportPath;
        File file = ResourceUtils.getFile("classpath:catalogoprecios_soloexistencias.jrxml");
        Map<String, Object> p = new HashMap<>();
        p.put("com", "" + cia);
        p.put("existencia", "" + 0);
        p.put("Fecha", "" + LocalDate.now());
        p.put("mostrarcosto", 0);
        byte[] logo = companyRepository.findById(cia).get().getImg();
        p.put("img", new ByteArrayInputStream(logo));
        p.put("user", vendedorRepository.findById(us).get().getNombreVendedor());
        p.put("mostrarexistencia", 1);
        p.put("nivel", 3);
        log.infoBlue("p:" + p);
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        try (Connection connection = dataSource.getConnection()) {
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, p, connection);
            JasperExportManager.exportReportToPdfFile(jasperPrint, path + "catalogoprecios_soloexistencias.pdf");
            HikariDataSource hikariDataSource = (HikariDataSource) jdbcTemplate.getDataSource();
            HikariPoolMXBean poolMXBean = hikariDataSource.getHikariPoolMXBean();
            int conexionesActivas = poolMXBean.getActiveConnections();
            log.infoRed("conexionesActivas:" + conexionesActivas);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "exito";
    }

    @Override
    public String generateReportOfPricesNoAgrupate(int cia, int us) throws FileNotFoundException, JRException {
        log.infoBlue(reportPath);
        String path = reportPath;
        File file = ResourceUtils.getFile("classpath:catalogo_general_de_precios_sin_agrupar.jrxml");
        Map<String, Object> p = new HashMap<>();
        p.put("cia", "" + cia);
        byte[] logo = companyRepository.findById(cia).get().getImg();
        p.put("company", companyRepository.findById(cia).get().getCompany());
        p.put("img", new ByteArrayInputStream(logo));
        p.put("user", vendedorRepository.findById(us).get().getNombreVendedor());
        log.infoBlue("p:" + p);
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        try (Connection connection = dataSource.getConnection()) {
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, p, connection);
            JasperExportManager.exportReportToPdfFile(jasperPrint, path + "catalogoprecios_soloexistencias_sin_agrupar.pdf");
            HikariDataSource hikariDataSource = (HikariDataSource) jdbcTemplate.getDataSource();
            HikariPoolMXBean poolMXBean = hikariDataSource.getHikariPoolMXBean();
            int conexionesActivas = poolMXBean.getActiveConnections();
            log.infoRed("conexionesActivas:" + conexionesActivas);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "exito";
    }

    @Override
    public String generateTransactionClient(int company, int idcliente, int usuario) throws FileNotFoundException, JRException {
        log.infoBlue(reportPath);
        String path = reportPath;
        File file = ResourceUtils.getFile("classpath:transacciones_cuenta_contometro.jrxml");
        Map<String, Object> p = new HashMap<>();
        p.put("company", ""+companyRepository.findById(company).get().getAbreviatura());
        p.put("idcliente", idcliente);
        p.put("usuario", vendedorRepository.findById(usuario).get().getNombreVendedor());
        log.infoBlue("p:" + p);
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        try (Connection connection = dataSource.getConnection()) {
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, p, connection);
            JasperExportManager.exportReportToPdfFile(jasperPrint, path + "transacciones_cliente.pdf");
            HikariDataSource hikariDataSource = (HikariDataSource) jdbcTemplate.getDataSource();
            HikariPoolMXBean poolMXBean = hikariDataSource.getHikariPoolMXBean();
            int conexionesActivas = poolMXBean.getActiveConnections();
            log.infoRed("conexionesActivas:" + conexionesActivas);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "exito";
    }
}
