package com.pizzati.clientes.services;

import net.sf.jasperreports.engine.JRException;

import java.io.FileNotFoundException;

public interface FacturasPorVencerService {
    String exportReport(String reportFormat, int cia,int idvendedor) throws FileNotFoundException, JRException;
}
