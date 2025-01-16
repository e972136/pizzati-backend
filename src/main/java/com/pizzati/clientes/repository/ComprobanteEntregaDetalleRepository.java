package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.ComprobanteEntregaDetalle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ComprobanteEntregaDetalleRepository extends JpaRepository<ComprobanteEntregaDetalle,Integer> {
    Optional<ComprobanteEntregaDetalle> findByProductoidAndComprobanteid(int productoid, int idcomprobante);
}
