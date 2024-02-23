package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Banco;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BancoRepository extends JpaRepository<Banco,Integer> {
    List<Banco> findAllByCia(int cia);


}
