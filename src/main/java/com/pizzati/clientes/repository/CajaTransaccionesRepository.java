package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.CajaTransacciones;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CajaTransaccionesRepository extends JpaRepository<CajaTransacciones, Integer> {
    List<CajaTransacciones> findAllByCajaid(int id);

}
