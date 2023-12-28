package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.dao.vistas.VistaProductosDisponibles;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VistaProductosDisponiblesRepository extends JpaRepository<VistaProductosDisponibles, Integer> {
    List<VistaProductosDisponibles> findAllByCia(int cia);
}
