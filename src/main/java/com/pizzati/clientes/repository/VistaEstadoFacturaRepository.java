package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.vistas.VistaEstadoFactura;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VistaEstadoFacturaRepository extends JpaRepository<VistaEstadoFactura,Integer> {
    List<VistaEstadoFactura> findAllByOrderByFechaDesc();
}
