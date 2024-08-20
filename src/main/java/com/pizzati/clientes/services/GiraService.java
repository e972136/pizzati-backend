package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.Gira;

import java.util.List;

public interface GiraService {
    List<Gira> findAllByCia(int cia);
}
