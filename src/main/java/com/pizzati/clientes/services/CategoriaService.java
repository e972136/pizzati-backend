package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.Categoria;
import com.pizzati.clientes.entity.Subcategoria;

import java.util.List;

public interface CategoriaService {
    List<Categoria> findAllByCia(int cia);
    List<Subcategoria> findAllByIdCategoria(int idcategoria);
}
