package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartamentoRepository extends JpaRepository<Departamento,Integer> {
}
