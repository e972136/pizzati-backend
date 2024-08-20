package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.Departamento;
import com.pizzati.clientes.repository.DepartamentoRepository;
import com.pizzati.clientes.services.DepartamentoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartamentoServiceImpl implements DepartamentoService {

    private final DepartamentoRepository departamentoRepository;

    public DepartamentoServiceImpl(DepartamentoRepository departamentoRepository) {
        this.departamentoRepository = departamentoRepository;
    }

    @Override
    public List<Departamento> findAll() {
        return departamentoRepository.findAll();
    }
}
