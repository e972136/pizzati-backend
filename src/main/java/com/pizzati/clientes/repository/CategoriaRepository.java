package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
    List<Categoria> findAllByCia(int cia);
}
