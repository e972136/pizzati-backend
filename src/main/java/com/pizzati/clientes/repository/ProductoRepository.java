package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.CatalogoClientes;
import com.pizzati.clientes.entity.Producto;
import com.pizzati.clientes.entity.dao.ProductoResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import javax.transaction.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;


public interface ProductoRepository extends JpaRepository<Producto,Integer> {
        List<Producto> findAllByCia(int cia);
        String sql="update producto set reserva=reserva+:re where cia=:cia and idproducto=:idproducto";
        @Query(value=sql,nativeQuery = true)
        @Modifying
        Integer reservarProducto(int idproducto, BigDecimal re,int cia);

        Optional<Producto> findByCodigo(String codigo);

        Optional<Producto> findByCodigoAndCia(String codigo, int cia);


        @Query(value = "UPDATE producto SET existencia = existencia + :cantidad where idproducto = :idProducto",
        nativeQuery = true)
        @Modifying
        Integer ingresarProducto(int cantidad,int idProducto);

}
