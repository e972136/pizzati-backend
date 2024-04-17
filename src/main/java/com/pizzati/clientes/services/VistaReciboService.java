package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.vistas.VistaRecibos;

import java.util.List;

public interface VistaReciboService {
    List<VistaRecibos> findAllByCiaAndIdfactura(int cia,int idfactura);
}
