package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.vistas.VistaFacturasComprobante;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VistaFacturasComprobanteRepository extends JpaRepository<VistaFacturasComprobante,Integer> {
    List<VistaFacturasComprobante> findAllByIdfacturaAndCia(int id, int cia);
}
