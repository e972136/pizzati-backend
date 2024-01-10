package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Tablas;
import com.pizzati.clientes.entity.dao.TablasDAO;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TablasRepository extends JpaRepository<Tablas,Integer> {
    List<TablasDAO> findAllByGrupo(String grupo);
}
