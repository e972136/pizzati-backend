package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Ciudad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CiudadRepository extends JpaRepository<Ciudad, Integer> {
    List<Ciudad> findAllByIdDepartamento(int idDepartamento);
}
