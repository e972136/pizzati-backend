package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.Producto;
import com.pizzati.clientes.entity.dao.ProductoResponse;
import com.pizzati.clientes.entity.dao.vistas.VistaProductosDisponibles;

import java.math.BigDecimal;
import java.util.List;

public interface ProductoService {
    ProductoResponse findById(int id);
    List<Producto> productosByCia(int cia);
    List<ProductoResponse> obtenerproductosResponse(int cia);
    Producto update(int id, Producto producto);

    Integer reservarProducto(int idproducto, BigDecimal re, int cia);

    List<VistaProductosDisponibles> findAllByCia(int cia);

    Producto getProducto(String idProducto, int cia);
}
