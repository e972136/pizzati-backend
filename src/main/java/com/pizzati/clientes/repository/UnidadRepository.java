package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Unidad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UnidadRepository extends JpaRepository<Unidad,Integer> {
    List<Unidad> findAllByCia(int cia);
}
