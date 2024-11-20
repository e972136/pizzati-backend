package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Marca;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MarcaRepository extends JpaRepository<Marca,Integer> {
    List<Marca> findAllByCia(int cia);
}
