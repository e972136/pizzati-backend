package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.FacturaDetalle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FacturaDetalleRepository extends JpaRepository<FacturaDetalle,Long> {

    List<FacturaDetalle> findByIdFactura(Long id);
}
