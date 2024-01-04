package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Caja;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CajaRepository extends JpaRepository<Caja, Integer> {
    List<Caja> findAllByIdusuarioAndCiaAndEstado(int idusuario, int cia, int estado);
}
