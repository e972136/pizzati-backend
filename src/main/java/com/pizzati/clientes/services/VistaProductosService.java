package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.vistas.VistaProductos;
import com.pizzati.clientes.entity.vistas.VistaProductosDisponibles;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface VistaProductosService {
    Page<VistaProductos> findAllByCia(int cia, Pageable page);

    Page<VistaProductos> findAllByCiaBusqueda(Integer cia, String busqueda, Pageable page);
}
