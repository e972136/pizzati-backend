package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.Vendedor;
import com.pizzati.clientes.repository.VendedorRepository;
import com.pizzati.clientes.services.VendedorService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VendedorServiceImpl implements VendedorService {

    private final VendedorRepository vendedorRepository;

    public VendedorServiceImpl(VendedorRepository vendedorRepository) {
        this.vendedorRepository = vendedorRepository;
    }

    @Override
    public List<Vendedor> findAllByCia(int cia) {
        return vendedorRepository.findAllByCiaOrderByNombreVendedor(cia);
    }

    @Override
    public Vendedor findById(int idvendedor) {
        return vendedorRepository.findById(idvendedor).orElse(null);
    }
}
