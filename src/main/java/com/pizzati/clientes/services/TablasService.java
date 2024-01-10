package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.dao.TablasDAO;

import java.util.List;

public interface TablasService {
    List<TablasDAO> findByGrupo(String grupo);
}
