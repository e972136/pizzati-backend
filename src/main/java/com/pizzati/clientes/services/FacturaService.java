package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.Factura;

import java.util.List;

public interface FacturaService {
    List<Factura> findAll(int cia);
    Factura findById(int facturaId,int cia);
    Factura findBynumerofactura(String numeroFactura, int cia);
}
