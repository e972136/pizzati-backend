package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.vistas.VistaEstadoFactura;

import java.util.List;

public interface VistaEstadoFacturaService {
    List<VistaEstadoFactura> findAllByOrderByFechaDesc();
}
