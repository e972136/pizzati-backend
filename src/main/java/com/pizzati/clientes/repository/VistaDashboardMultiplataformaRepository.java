package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.vistas.VistaDashboardMultiplataforma;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VistaDashboardMultiplataformaRepository extends JpaRepository<VistaDashboardMultiplataforma, Integer> {
    List<VistaDashboardMultiplataforma> findAllByCia(int cia);
}
