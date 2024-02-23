package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.VendedorGira;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VendedorGiraRepository extends JpaRepository<VendedorGira,Integer> {
    List<VendedorGira> findAllByCiaAndIdvendedor(int cia, int idvendedor);
}
