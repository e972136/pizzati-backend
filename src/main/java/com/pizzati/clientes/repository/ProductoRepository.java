package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.CatalogoClientes;
import com.pizzati.clientes.entity.Producto;
import com.pizzati.clientes.entity.dao.ProductoResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import javax.transaction.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    List<Producto> findAllByCia(int cia);

    String sql = "update producto set reserva=reserva+:re where cia=:cia and idproducto=:idproducto";

    @Query(value = sql, nativeQuery = true)
    @Modifying
    Integer reservarProducto(int idproducto, BigDecimal re, int cia);

    Optional<Producto> findByCodigo(String codigo);

    Optional<Producto> findByCodigoAndCia(String codigo, int cia);


    @Query(value = "UPDATE producto SET existencia = existencia + :cantidad where idproducto = :idProducto",
            nativeQuery = true)
    @Modifying
    Integer ingresarProducto(int cantidad, int idProducto);

    @Query(value = "SELECT *,p.existencia>0 as tiene FROM producto p WHERE cia=:cia",nativeQuery = true)
    Page<Producto> findAllByCia(int cia, Pageable page);

    @Query(value = "SELECT *,p.existencia>0 as tiene  FROM producto p WHERE cia=:cia and (descripcion LIKE %:s% or codigo LIKE  %:s%)", nativeQuery = true)
    Page<Producto> searchByCiaAndBusqueda(Integer cia, String s, Pageable page);

    @Query(value = "SELECT *,p.existencia>0 as tiene FROM producto p WHERE cia=:cia and ((descripcion LIKE %:s% and descripcion LIKE %:s1%) or (codigo LIKE  %:s%))", nativeQuery = true)
    Page<Producto> searchByCiaAndBusqueda1AndBusqueda2(Integer cia, String s, String s1, Pageable page);

    @Query(value = "SELECT *,m.existencia>0 as tiene FROM producto m WHERE m.cia=:cia and (m.descripcion LIKE %:s% and m.descripcion LIKE %:s1% and m.descripcion LIKE %:s2%)", nativeQuery = true)
    Page<Producto> searchByCiaAndBusqueda1AndBusqueda2AndBusqueda3(Integer cia, String s, String s1, String s2, Pageable page);

    @Query(value = "SELECT *,m.existencia>0 as tiene FROM producto m WHERE m.cia=:cia and (m.descripcion LIKE %:s% and m.descripcion LIKE %:s1% and m.descripcion LIKE %:s2% and m.descripcion LIKE %:s3%)", nativeQuery = true)
    Page<Producto> searchByCiaAndBusqueda1AndBusqueda2AndBusqueda3AndBusqueda4(Integer cia, String s, String s1, String s2, String s3, Pageable page);
}
