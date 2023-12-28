package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.dao.vistas.VistaClientesSaldo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VistaClientesSaldoRepository extends JpaRepository<VistaClientesSaldo,Long> {
    List<VistaClientesSaldo> findAllByCiaOrderByNombre(int cia);
}
