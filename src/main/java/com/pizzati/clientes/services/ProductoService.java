package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.Producto;
import com.pizzati.clientes.entity.dao.ConsultaProducto;
import com.pizzati.clientes.entity.dao.ProductoResponse;
import com.pizzati.clientes.entity.vistas.VistaProductosDisponibles;
import net.sf.jasperreports.engine.JRException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.io.FileNotFoundException;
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

    Page<VistaProductosDisponibles> findAllByCia(int cia, Pageable page);

    Page<VistaProductosDisponibles> findAllByCiaBusqueda(Integer cia, String busqueda, Pageable page);

    void generarReporte(String format)throws FileNotFoundException, JRException;


    Producto getProducto(String codigoProducto);

    ConsultaProducto consultaProducto(int idproducto, int cia, int codUser);
}
