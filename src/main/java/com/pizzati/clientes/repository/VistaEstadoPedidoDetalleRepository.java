package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.dao.vistas.VistaEstadoPedidoDetalle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VistaEstadoPedidoDetalleRepository extends JpaRepository<VistaEstadoPedidoDetalle,Integer> {
    List<VistaEstadoPedidoDetalle> findAllByIdpedidoAndCia(int idpedido, int cia);
}
