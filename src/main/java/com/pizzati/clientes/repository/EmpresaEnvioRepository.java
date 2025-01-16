package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.EmpresaEnvio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmpresaEnvioRepository extends JpaRepository<EmpresaEnvio,Integer> {
    List<EmpresaEnvio> findAllByCia(int cia);
}

