package com.pizzati.clientes.services;

import net.sf.jasperreports.engine.JRException;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Map;

public interface CobrosService {
    public byte[] generateReport(String fi, String ff, int idvendedor) throws JRException, IOException, SQLException;
}
