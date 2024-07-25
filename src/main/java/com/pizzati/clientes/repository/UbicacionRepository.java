package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Ubicacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UbicacionRepository extends JpaRepository<Ubicacion,Integer> {
    List<Ubicacion> findAllByCia(int cia);
}
