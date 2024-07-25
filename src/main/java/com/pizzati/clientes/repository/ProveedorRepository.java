package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProveedorRepository extends JpaRepository<Proveedor,Integer> {
   List<Proveedor> findAllByCia(int cia);
}
