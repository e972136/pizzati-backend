package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.repository.TablasRepository;
import com.pizzati.clientes.services.TablasService;
import com.pizzati.clientes.entity.dao.TablasDAO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TablasServiceImpl implements TablasService {

    private final TablasRepository tablasRepository;

    public TablasServiceImpl(TablasRepository tablasRepository) {
        this.tablasRepository = tablasRepository;
    }

    @Override
    public List<TablasDAO> findByGrupo(String grupo) {
        return tablasRepository.findAllByGrupo(grupo);
    }
}
