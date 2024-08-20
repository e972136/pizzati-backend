package com.pizzati.clientes.services;

import net.sf.jasperreports.engine.JRException;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;

public interface CobrosService {
    public String generateReport(String fi, String ff, int idvendedor,int cia) throws JRException, IOException, SQLException;
    public String generateOrder(int pedido, int us, int cia) throws JRException, IOException, SQLException;
    public String generateOrder1(int pedido, int us, int cia) throws JRException, IOException, SQLException;
    public String generateComprasClienteVendedor(String anio, int com, int us) throws FileNotFoundException, JRException;
    public String generateReportOfPrices(int cia,int us) throws FileNotFoundException, JRException;
    public String generateReportOfPricesNoAgrupate(int cia,int us) throws FileNotFoundException, JRException;
    public String generateTransactionClient(int company,int idcliente, int usuario) throws FileNotFoundException, JRException;



}
