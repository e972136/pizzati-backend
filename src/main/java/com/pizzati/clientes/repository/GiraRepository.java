package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Gira;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GiraRepository extends JpaRepository<Gira, Integer> {
    List<Gira> findAllByCia(int cia);
}
