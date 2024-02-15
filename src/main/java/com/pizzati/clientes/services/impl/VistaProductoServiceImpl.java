package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.vistas.VistaProductos;
import com.pizzati.clientes.entity.vistas.VistaProductosDisponibles;
import com.pizzati.clientes.repository.VistaProductosRepository;
import com.pizzati.clientes.services.VistaProductosService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VistaProductoServiceImpl implements VistaProductosService {
    private final VistaProductosRepository vistaProductosRepository;

    public VistaProductoServiceImpl(VistaProductosRepository vistaProductosRepository) {
        this.vistaProductosRepository = vistaProductosRepository;
    }


    @Override
    public Page<VistaProductos> findAllByCia(int cia, Pageable page) {
        return vistaProductosRepository.findAllByCiaOrderByDescripcion(cia,page);
    }

    @Override
    public Page<VistaProductos> findAllByCiaBusqueda(Integer cia, String busqueda, Pageable page) {
        return vistaProductosRepository.findAllByCiaAndDescripcionContainingIgnoreCaseOrCiaAndCodigoContainingIgnoreCase(cia,busqueda,cia,busqueda,page);
    }
}
