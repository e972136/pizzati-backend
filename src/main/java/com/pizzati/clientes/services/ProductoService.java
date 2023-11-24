package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.Producto;
import com.pizzati.clientes.entity.dao.ProductoResponse;
import com.pizzati.clientes.entity.vistas.VistaProductosDisponibles;

import java.util.List;

public interface ProductoService {
    ProductoResponse findById(int id);
    List<Producto> productosByCia(int cia);

    Producto update(int id, Producto producto);

    List<VistaProductosDisponibles> findAllByCia(int cia);
}
