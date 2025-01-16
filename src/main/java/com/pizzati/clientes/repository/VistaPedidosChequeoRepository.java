package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.vistas.VistaPedidosChequeo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VistaPedidosChequeoRepository extends JpaRepository<VistaPedidosChequeo,Integer> {
    List<VistaPedidosChequeo> findAllByIdordenAndCia(int id, int cia);
}
