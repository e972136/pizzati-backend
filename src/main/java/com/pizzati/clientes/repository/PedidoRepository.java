package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Pedido;
import com.pizzati.clientes.utilities.EstadosPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
    String sql="select max(numero_orden)+1 from orden_de_pedido";
    @Query(value=sql,nativeQuery = true)
    Integer maxvalue();


    List<Pedido> findAllByEstadoAndCiaOrderByIdDesc(int estado, int cia);

    List<Pedido> findAllByEstadoOrEstado(int estadosPedido, int estadosPedido1);
}
