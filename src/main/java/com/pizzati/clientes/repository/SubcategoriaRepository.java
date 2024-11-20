package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Subcategoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubcategoriaRepository extends JpaRepository<Subcategoria, Integer> {
    List<Subcategoria> findAllByIdCategoria(int idcategoria);
}
