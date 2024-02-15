package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.AppRecibos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppRecibosRepository extends JpaRepository<AppRecibos,Integer> {

    Optional<AppRecibos> findFirstByNreciboAndCia(Integer id, int cia);

}
