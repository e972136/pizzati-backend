package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.PedidoDetalle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PedidoDetalleRepository extends JpaRepository<PedidoDetalle,Integer> {
    List<PedidoDetalle> findAllByIdpedidoAndCia(int idpedido, int cia);

}
