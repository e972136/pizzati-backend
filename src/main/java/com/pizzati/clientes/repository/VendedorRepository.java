package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Vendedor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VendedorRepository extends JpaRepository<Vendedor,Integer> {
    List<Vendedor> findAllByCiaOrderByNombreVendedor(int cia);
}
