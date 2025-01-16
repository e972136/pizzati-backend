package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.vistas.VistaFacturasComprobante;

import java.util.List;

public interface VistaFacturasComprobanteService {
    List<VistaFacturasComprobante> findAllByIdfacturaAndCia(int id,int cia);
}
