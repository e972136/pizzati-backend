package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.vistas.VistaClientesDisponible;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VistaClientesDisponibleRepository extends JpaRepository<VistaClientesDisponible,Integer> {
    VistaClientesDisponible findById(int id);
    List<VistaClientesDisponible> findAllByCiaOrderByNombre(int cia);
}