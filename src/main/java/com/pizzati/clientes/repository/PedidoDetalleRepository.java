package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.PedidoDetalle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface PedidoDetalleRepository extends JpaRepository<PedidoDetalle,Integer> {

}
