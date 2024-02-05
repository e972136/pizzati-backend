package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.Cheque;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChequeRepository extends JpaRepository<Cheque,Integer> {
    List<Cheque> findAllByCiaAndCuentaId(int cia, int cuenta);

    List<Cheque> findAllByCia(int cia);
}
