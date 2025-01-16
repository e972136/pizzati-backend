package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.vistas.VistaEstadoPedido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VistaEstadoPedidoRepository extends JpaRepository<VistaEstadoPedido, Integer> {
    List<VistaEstadoPedido> findAllByCiaAndUsuarioOrderByFechaDesc(int cia, int usuario);
    List<VistaEstadoPedido> findAllByCiaOrderByFechaDesc(int cia);
}
