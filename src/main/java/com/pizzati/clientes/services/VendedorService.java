package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.Vendedor;
import com.pizzati.clientes.entity.dao.VendedorVentasDto;

import java.util.List;

public interface VendedorService {
    List<Vendedor> findAllByCia(int cia);

    Vendedor findById(int idvendedor);

    List<VendedorVentasDto> findVentasCia(int cia);

    List<Vendedor> findAll();
}
