package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Vendedor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendedorRepository extends JpaRepository<Vendedor,Integer> {
}
