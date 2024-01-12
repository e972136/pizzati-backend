package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.vistas.VistaProductosDisponibles;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VistaProductosDisponiblesRepository extends JpaRepository<VistaProductosDisponibles, Integer> {
    List<VistaProductosDisponibles> findAllByCia(int cia);

    Page<VistaProductosDisponibles> findAllByCiaOrderByDescripcion(int cia, Pageable page);

    Page<VistaProductosDisponibles> findAllByCiaAndDescripcionContainingIgnoreCaseOrCiaAndCodigoContainingIgnoreCase(Integer cia, String busqueda1, Integer integer, String busqueda2, Pageable page);
}
