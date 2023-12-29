package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.vistas.VistaFacturasPendientes;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VistaFacturasPendientesRepository extends JpaRepository<VistaFacturasPendientes,Integer> {

    List<VistaFacturasPendientes> findAllByIdcliente(int idcliente);
}
