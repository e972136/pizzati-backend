package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.vistas.VistaProductos;
import com.pizzati.clientes.entity.vistas.VistaProductosDisponibles;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VistaProductosRepository extends JpaRepository<VistaProductos, Integer> {
    Page<VistaProductos> findAllByCiaOrderByDescripcion(int cia, Pageable page);

    Page<VistaProductos> findAllByCiaAndDescripcionContainingIgnoreCaseOrCiaAndCodigoContainingIgnoreCase(Integer cia, String busqueda1, Integer integer, String busqueda2, Pageable page);
}
