package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.Ciudad;
import com.pizzati.clientes.repository.CiudadRepository;
import com.pizzati.clientes.services.CiudadeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CiudadServiceImpl implements CiudadeService {

    private final CiudadRepository ciudadRepository;

    public CiudadServiceImpl(CiudadRepository ciudadRepository) {
        this.ciudadRepository = ciudadRepository;
    }

    @Override
    public List<Ciudad> findAllByIdDepartamento(int idDepartamento) {
        return ciudadRepository.findAllByIdDepartamento(idDepartamento);
    }

    @Override
    public List<Ciudad> findAll() {
        return ciudadRepository.findAll();
    }
}
