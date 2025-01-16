package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.vistas.VistaPedidosChequeo;

import java.util.List;

public interface VistaPedidosChequeoService {
    List<VistaPedidosChequeo> findAllByIdordenAndCia(int id, int cia);
}