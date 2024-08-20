package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.vistas.VistaDashboardMultiplataforma;

import java.util.List;

public interface VistaDashboardMultiplataformaService {
    List<VistaDashboardMultiplataforma> findAllByCia(int cia);
}
