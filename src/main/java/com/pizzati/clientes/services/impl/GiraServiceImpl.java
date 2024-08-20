package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.Gira;
import com.pizzati.clientes.repository.GiraRepository;
import com.pizzati.clientes.services.GiraService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GiraServiceImpl implements GiraService {

    private final GiraRepository giraRepository;

    public GiraServiceImpl(GiraRepository giraRepository) {
        this.giraRepository = giraRepository;
    }

    @Override
    public List<Gira> findAllByCia(int cia) {
        return giraRepository.findAllByCia(cia);
    }
}
