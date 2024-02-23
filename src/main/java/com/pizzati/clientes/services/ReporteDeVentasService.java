package com.pizzati.clientes.services;

import net.sf.jasperreports.engine.JRException;

import java.io.FileNotFoundException;

public interface ReporteDeVentasService {
    String exportReport(String reportFormat,int cia,int idvendedor, String fi, String ff, String gi, String gf) throws FileNotFoundException, JRException;
}
