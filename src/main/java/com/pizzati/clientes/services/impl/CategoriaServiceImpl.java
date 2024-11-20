package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.Categoria;
import com.pizzati.clientes.entity.Subcategoria;
import com.pizzati.clientes.repository.CategoriaRepository;
import com.pizzati.clientes.repository.SubcategoriaRepository;
import com.pizzati.clientes.services.CategoriaService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CategoriaServiceImpl implements CategoriaService {
    private final CategoriaRepository categoriaRepository;
    private final SubcategoriaRepository subcategoriaRepository;

    public CategoriaServiceImpl(CategoriaRepository categoriaRepository, SubcategoriaRepository subcategoriaRepository) {
        this.categoriaRepository = categoriaRepository;
        this.subcategoriaRepository = subcategoriaRepository;
    }

    @Override
    public List<Categoria> findAllByCia(int cia) {
        return categoriaRepository.findAllByCia(cia);
    }

    @Override
    public List<Subcategoria> findAllByIdCategoria(int idcategoria) {
        return subcategoriaRepository.findAllByIdCategoria(idcategoria);
    }
}
