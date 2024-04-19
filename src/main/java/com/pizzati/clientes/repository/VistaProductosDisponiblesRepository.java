package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.vistas.VistaProductosDisponibles;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface VistaProductosDisponiblesRepository extends JpaRepository<VistaProductosDisponibles, Integer> {

    List<VistaProductosDisponibles> findAllByCia(int cia);
    @Query(value = "SELECT * FROM productos_disponibles WHERE cia=:cia",nativeQuery = true)
    Page<VistaProductosDisponibles> searchByCiaAndBusqueda(Integer cia, Pageable page);

    Page<VistaProductosDisponibles> findAllByCiaOrderByDescripcion(int cia, Pageable page);


    Page<VistaProductosDisponibles> findAllByCiaAndDescripcionContainingIgnoreCaseOrCiaAndCodigoContainingIgnoreCase(Integer cia, String busqueda1, Integer integer, String busqueda2, Pageable page);

    @Query(value = "SELECT * FROM productos_disponibles WHERE cia=:cia and (descripcion LIKE %:s% or codigo LIKE  %:s%)",nativeQuery = true)
    Page<VistaProductosDisponibles> searchByCiaAndBusqueda(Integer cia, String s, Pageable page);

    @Query(value = "SELECT * FROM productos_disponibles WHERE cia=:cia and ((descripcion LIKE %:s% and descripcion LIKE %:s1%) or (codigo LIKE  %:s% or codigo LIKE  %:s1%))",nativeQuery = true)
    Page<VistaProductosDisponibles> searchByCiaAndBusqueda1AndBusqueda2(Integer cia, String s, String s1, Pageable page);

    @Query(value = "SELECT * FROM productos_disponibles m WHERE m.cia=:cia and (m.descripcion LIKE %:s% and m.descripcion LIKE %:s1% and m.descripcion LIKE %:s2%)",nativeQuery = true)
    Page<VistaProductosDisponibles> searchByCiaAndBusqueda1AndBusqueda2AndBusqueda3(Integer cia, String s, String s1, String s2, Pageable page);

    @Query(value = "SELECT * FROM productos_disponibles m WHERE m.cia=:cia and (m.descripcion LIKE %:s% and m.descripcion LIKE %:s1% and m.descripcion LIKE %:s2% and m.descripcion LIKE %:s3%)",nativeQuery = true)
    Page<VistaProductosDisponibles> searchByCiaAndBusqueda1AndBusqueda2AndBusqueda3AndBusqueda4(Integer cia, String s, String s1, String s2, String s3, Pageable page);
}
