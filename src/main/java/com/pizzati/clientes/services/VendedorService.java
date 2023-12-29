package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.Vendedor;

import java.util.List;

public interface VendedorService {
    List<Vendedor> findAllByCia(int cia);

    Vendedor findById(int idvendedor);
}
