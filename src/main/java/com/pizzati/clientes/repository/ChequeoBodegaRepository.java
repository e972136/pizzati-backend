package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.ChequeoBodega;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ChequeoBodegaRepository extends JpaRepository<ChequeoBodega,Integer> {
    Optional<ChequeoBodega> findByIdorden(int id );
}
