package com.pizzati.clientes.services;

import net.sf.jasperreports.engine.JRException;

import java.io.FileNotFoundException;

public interface CatalogoClientesService{
    String exportReport(String reportFormat,int cia) throws FileNotFoundException, JRException;
}
