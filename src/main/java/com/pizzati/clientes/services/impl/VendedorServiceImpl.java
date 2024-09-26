package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.Vendedor;
import com.pizzati.clientes.entity.dao.VendedorVentasDto;
import com.pizzati.clientes.repository.VendedorRepository;
import com.pizzati.clientes.services.VendedorService;
import com.pizzati.clientes.utilities.LoggerColor;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VendedorServiceImpl implements VendedorService {
    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));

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

    @Override
    public List<VendedorVentasDto> findVentasCia(int cia) {
        log.info("findVentasCia");
        return  vendedorRepository.traerVentas();
    }

    @Override
    public List<Vendedor> findAll() {
        return vendedorRepository.findAll();
    }
}
