package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto,Integer> {
        List<Producto> findAllByCia(int cia);
}
