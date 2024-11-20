package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.MarcaProveedor;
import com.pizzati.clientes.repository.MarcaRepository;
import com.pizzati.clientes.repository.ProveedorRepository;
import com.pizzati.clientes.repository.UbicacionRepository;
import com.pizzati.clientes.repository.UnidadRepository;
import com.pizzati.clientes.services.MarcaProveedorService;
import org.springframework.stereotype.Service;

@Service
public class MarcaProveedorServiceImpl implements MarcaProveedorService {
    private final MarcaRepository marcaRepository;
    private final ProveedorRepository proveedorRepository;
    private final UbicacionRepository ubicacionRepository;
    private final UnidadRepository unidadRepository;
    public MarcaProveedorServiceImpl(MarcaRepository marcaRepository, ProveedorRepository proveedorRepository, UbicacionRepository ubicacionRepository, UnidadRepository unidadRepository) {
        this.marcaRepository = marcaRepository;
        this.proveedorRepository = proveedorRepository;
        this.ubicacionRepository = ubicacionRepository;
        this.unidadRepository = unidadRepository;
    }
    @Override
    public MarcaProveedor findAllByCia(int cia) {
        MarcaProveedor marcaProveedor=new MarcaProveedor();
        marcaProveedor.setMarca(marcaRepository.findAllByCia(cia));
        marcaProveedor.setProveedor(proveedorRepository.findAllByCia(cia));
        marcaProveedor.setUbicacion(ubicacionRepository.findAllByCia(cia));
        marcaProveedor.setUnidad(unidadRepository.findAllByCia(cia));
        return marcaProveedor;
    }
}